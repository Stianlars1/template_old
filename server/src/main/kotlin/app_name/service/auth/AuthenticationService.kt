package app_name.service.auth

import org.slf4j.LoggerFactory
import org.springframework.beans.factory.annotation.Value
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import org.springframework.web.client.RestTemplate
import app_name.core.dto.auth.*
import app_name.core.model.OAuthConnection
import app_name.core.model.RefreshToken
import app_name.core.model.User
import app_name.core.model.enums.OAuthProvider
import app_name.core.repository.OAuthConnectionRepository
import app_name.core.repository.RefreshTokenRepository
import app_name.core.repository.UserRepository
import app_name.service.auth.Oauth.AppleOAuth2Service
import app_name.service.auth.Oauth.GoogleOAuth2Service
import app_name.service.auth.Oauth.OAuth2UserInfo
import app_name.service.mail.MailService
import app_name.service.tokens.EmailVerificationService
import app_name.utilities.runAsyncWithLogging
import java.time.Instant
import java.util.concurrent.CompletableFuture

@Service
@Transactional(readOnly = false)
class AuthenticationService(
    private val userRepository: UserRepository,
    private val refreshTokenRepository: RefreshTokenRepository,
    private val oAuthRepository: OAuthConnectionRepository,
    private val passwordEncoder: PasswordEncoder,
    private val jwtService: JwtService,
    @Value("\${jwt.refresh-token-expiration}")
    private val refreshExpiration: Long,

    private val googleOAuth2Service: GoogleOAuth2Service,
    private val appleOAuth2Service: AppleOAuth2Service,
    @Value("\${recaptcha.secret}")
    private val recaptchaSecret: String,
    private val restTemplate: RestTemplate,
    private val mailService: MailService,
    private val emailVerificationService: EmailVerificationService,


    ) {

    val logger = LoggerFactory.getLogger(AuthenticationService::class.java)

    fun isUsernameOrEmailTaken(username: String?, email: String?): Boolean {
        return userRepository.existsByUsernameOrEmail(username, email)
    }

    fun register(request: RegisterRequest): AuthResponse {
        // Check if email or username already exists
        if (userRepository.existsByEmail(request.email)) {
            throw IllegalArgumentException("Email already registered")
        }
        if (userRepository.existsByUsername(request.username)) {
            throw IllegalArgumentException("Username already taken")
        }

        // Create new user
        val user = User(
            email = request.email,
            password = passwordEncoder.encode(request.password),
            username = request.username,
            firstName = request.firstName,
            lastName = request.lastName,
            displayName = request.displayName
        )

        val savedUser = userRepository.save(user)


        // Generate tokens
        val accessToken = jwtService.generateAccessToken(savedUser)
        val refreshToken = createRefreshToken(savedUser)

        // Send welcome mail
        val verificationToken = emailVerificationService.generateTokenForUser(user)

        // Send welcome email asynchronously
        CompletableFuture.runAsync {
            try {
                mailService.sendWelcomeEmail(user, verificationToken)
            } catch (ex: Exception) {
                logger.error("Failed to send welcome email", ex)

            }
        }

        runAsyncWithLogging(
            logger,
            "Failed to send welcome email"
        ) {
            mailService.sendWelcomeEmail(user, verificationToken)
        }


        return AuthResponse(
            accessToken = accessToken,
            refreshToken = refreshToken.token,
            user = savedUser.toDTO()
        )
    }

    fun login(request: LoginRequest): AuthResponse {
        // Find user by email
        println("request: $request")
        val user = userRepository.findByEmail(request.email)
            ?: throw IllegalArgumentException("Invalid email")

        // Verify password
        if (!passwordEncoder.matches(request.password, user.password)) {
            throw IllegalArgumentException("Invalid password")
        }

        // Generate tokens
        val accessToken = jwtService.generateAccessToken(user)
        val refreshToken = createRefreshToken(user)

        return AuthResponse(
            accessToken = accessToken,
            refreshToken = refreshToken.token,
            user = user.toDTO()
        )
    }

    fun refreshToken(refreshToken: String): AuthResponse {
        // Find refresh token in database
        val token = refreshTokenRepository.findByToken(refreshToken)
            ?: throw IllegalArgumentException("Invalid refresh token")

        // Check if token is expired or revoked
        if (token.expiresAt.isBefore(Instant.now()) || token.revoked) {
            throw IllegalArgumentException("Refresh token is expired or revoked")
        }

        // Revoke the used refresh token
        token.revoked = true
        refreshTokenRepository.save(token)

        // Get user and generate new tokens
        val user = token.user
        val newAccessToken = jwtService.generateAccessToken(user)
        val newRefreshToken = createRefreshToken(user)

        return AuthResponse(
            accessToken = newAccessToken,
            refreshToken = newRefreshToken.token,
            user = user.toDTO()
        )
    }

    private fun createRefreshToken(user: User): RefreshToken {
        // Revoke any existing refresh tokens
        refreshTokenRepository.findByUserAndRevoked(user, false).forEach {
            it.revoked = true
            refreshTokenRepository.save(it)
        }

        val refreshToken = RefreshToken(
            user = user,
            token = jwtService.generateRefreshToken(user),
            expiresAt = Instant.now().plusMillis(refreshExpiration)
        )

        return refreshTokenRepository.save(refreshToken)
    }


    // 0auth
    fun oauthSignIn(idToken: String, provider: OAuthProvider): AuthResponse {
        // Verify the token and get user info
        val oauth2UserInfo = when (provider) {
            OAuthProvider.GOOGLE -> googleOAuth2Service.verifyIdToken(idToken)
            OAuthProvider.APPLE -> appleOAuth2Service.verifyIdToken(idToken)
        }

        // Check if OAuth connection exists
        val oauthConnection = oAuthRepository
            .findByProviderAndProviderUserId(provider, oauth2UserInfo.providerId)

        if (oauthConnection != null) {
            // User exists, generate tokens and return
            val user = oauthConnection.user
            return createAuthResponse(user)
        }

        // Check if user exists with same email
        val existingUser = userRepository.findByEmail(oauth2UserInfo.email)

        val user = if (existingUser != null) {
            // Link OAuth to existing account
            linkOAuthToUser(existingUser, oauth2UserInfo, provider)
            existingUser
        } else {
            // Create new user
            createUserFromOAuth(oauth2UserInfo, provider)
        }

        return createAuthResponse(user)
    }


    fun verifyRecaptcha(token: String): RecaptchaVerificationResponse {
        try {
            val url = "https://www.google.com/recaptcha/api/siteverify?secret=${recaptchaSecret}&response=${token}"

            val response = restTemplate.postForObject(
                url,
                null,
                Map::class.java
            )

            response?.let {
                val success = it["success"] as Boolean
                val score = it["score"] as? Double

                return RecaptchaVerificationResponse(
                    success = success,
                    score = score
                )
            }

            return RecaptchaVerificationResponse(
                success = false,
                error = "Invalid response from reCAPTCHA"
            )
        } catch (e: Exception) {
            return RecaptchaVerificationResponse(
                success = false,
                error = "Failed to verify reCAPTCHA: ${e.message}"
            )
        }
    }

    private fun createUserFromOAuth(
        userInfo: OAuth2UserInfo,
        provider: OAuthProvider,
    ): User {
        val username = generateUniqueUsername(userInfo.email)

        val user = User(
            email = userInfo.email,
            password = null, // OAuth users don't have password
            username = username,
            firstName = userInfo.firstName ?: "",
            lastName = userInfo.lastName ?: "",
            displayName = userInfo.displayName ?: username,
            profilePictureOriginal = userInfo.pictureUrl,
            profilePictureThumbnail = userInfo.pictureUrl,
            emailVerified = true // OAuth emails are verified
        )

        val savedUser = userRepository.save(user)

        // Create OAuth connection
        createOAuthConnection(savedUser, userInfo, provider)

        return savedUser
    }

    private fun linkOAuthToUser(
        user: User,
        userInfo: OAuth2UserInfo,
        provider: OAuthProvider,
    ) {
        createOAuthConnection(user, userInfo, provider)
    }

    private fun createOAuthConnection(
        user: User,
        userInfo: OAuth2UserInfo,
        provider: OAuthProvider,
    ) {
        val oauthConnection = OAuthConnection(
            user = user,
            provider = provider,
            providerUserId = userInfo.providerId,
            email = userInfo.email
        )
        oAuthRepository.save(oauthConnection)
    }

    private fun generateUniqueUsername(email: String): String {
        val baseUsername = email.substringBefore("@")
        var username = baseUsername
        var counter = 1

        while (userRepository.existsByUsername(username)) {
            username = "$baseUsername${counter++}"
        }

        return username
    }

    private fun createAuthResponse(user: User): AuthResponse {
        val accessToken = jwtService.generateAccessToken(user)
        val refreshToken = createRefreshToken(user)

        return AuthResponse(
            accessToken = accessToken,
            refreshToken = refreshToken.token,
            user = user.toDTO()
        )
    }

    private fun User.toDTO() = AuthUserDTO(
        id = id,
        email = email,
        username = username,
        displayName = displayName,
        role = role,
        status = status
    )
}