package app_name.service.tokens

import org.springframework.stereotype.Service
import app_name.core.model.EmailVerificationToken
import app_name.core.model.User
import app_name.core.model.enums.AccountStatus
import app_name.core.repository.EmailVerificationTokenRepository
import app_name.core.repository.UserRepository
import java.time.Instant


@Service
class EmailVerificationService(
    private val emailVerificationTokenRepository: EmailVerificationTokenRepository,
    private val userRepository: UserRepository,
) {
    /**
     * Creates or updates the verification token for the user, returning the raw token
     */
    fun generateTokenForUser(user: User): String {
        val rawToken = generateSecureRandomToken()
        val hashedToken = hashTokenDeterministically(rawToken)
        // Set expiry to 48 hours from now
        val expiryTime = Instant.now().plusSeconds(48 * 3600)

        val existingToken = emailVerificationTokenRepository.findByUser(user)

        if (existingToken != null) {
            existingToken.hashedToken = hashedToken
            existingToken.expiryDate = expiryTime
            existingToken.isVerified = false
            emailVerificationTokenRepository.save(existingToken)
        } else {
            val newToken = EmailVerificationToken(
                hashedToken = hashedToken,
                user = user,
                expiryDate = expiryTime
            )
            emailVerificationTokenRepository.save(newToken)
        }

        return rawToken
    }

    /**
     * Validates and processes the verification token
     * Returns true if verification was successful
     */
    fun verifyEmail(rawToken: String): Boolean {
        val hashedToken = hashTokenDeterministically(rawToken)
        val tokenEntity = emailVerificationTokenRepository.findByHashedToken(hashedToken)
            ?: return false

        if (tokenEntity.expiryDate.isBefore(Instant.now()) || tokenEntity.isVerified) {
            return false
        }

        // Mark the token as verified
        tokenEntity.isVerified = true
        emailVerificationTokenRepository.save(tokenEntity)

        // Update user's email verification status
        val user = tokenEntity.user
        user.status = AccountStatus.ACTIVE
        userRepository.save(user)

        return true
    }

    fun cleanupExpiredTokens() {
        emailVerificationTokenRepository.deleteAllByExpiryDateBefore(Instant.now())
    }


}