package app_name.controller.auth

import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import app_name.core.dto.auth.*
import app_name.core.model.enums.OAuthProvider
import app_name.service.auth.AuthenticationService
import app_name.service.mail.MailService

@RestController
@RequestMapping("/api/auth")
class AuthController(
    private val authenticationService: AuthenticationService,
    private val mailService: MailService,
) {
    @PostMapping("/sign-up")
    fun register(
        @RequestBody
        request: RegisterRequest,
    ): ResponseEntity<AuthResponse> {
        println("Received registration request for email: ${request.email}")  // Debug log
        try {
            val response = authenticationService.register(request)

            return ResponseEntity.ok(response)
        } catch (e: Exception) {
            println("Error during registration: ${e.message}")  // Debug log
            throw e
        }
    }

    @PostMapping("/sign-in")
    fun login(
        @RequestBody
        request: LoginRequest,
    ): ResponseEntity<AuthResponse> {
        return ResponseEntity.ok(authenticationService.login(request))
    }

    @PostMapping("/refresh")
    fun refreshToken(
        @RequestBody
        request: RefreshTokenRequest,
    ): ResponseEntity<AuthResponse> {
        return ResponseEntity.ok(authenticationService.refreshToken(request.refreshToken))
    }

    @PostMapping("/oauth/google")
    fun googleSignIn(
        @RequestBody
        request: OAuth2SignInRequest,
    ): ResponseEntity<AuthResponse> {
        return ResponseEntity.ok(
            authenticationService.oauthSignIn(
                request.idToken, OAuthProvider.GOOGLE
            )
        )
    }

    @PostMapping("/oauth/apple")
    fun appleSignIn(
        @RequestBody
        request: OAuth2SignInRequest,
    ): ResponseEntity<AuthResponse> {
        return ResponseEntity.ok(
            authenticationService.oauthSignIn(
                request.idToken, OAuthProvider.APPLE
            )
        )
    }


    @GetMapping("/check")
    fun checkUsernameOrEmail(
        @RequestParam(required = false)
        username: String?,
        @RequestParam(required = false)
        email: String?,
    ): ResponseEntity<Boolean> {
        println("Checking if username or email is taken...")  // Debug log
        println("Username: $username, Email: $email")  // Debug log
        val isTaken = authenticationService.isUsernameOrEmailTaken(username, email)
        println("isTaken $isTaken")
        return ResponseEntity.ok(isTaken)
    }


    @PostMapping("/verify-recaptcha")
    fun verifyRecaptcha(
        @RequestBody
        request: RecaptchaVerificationRequest,
    ): ResponseEntity<RecaptchaVerificationResponse> {
        return ResponseEntity.ok(authenticationService.verifyRecaptcha(request.token))
    }
}