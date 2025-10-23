package app_name.service.tokens

import org.springframework.stereotype.Service
import app_name.core.model.PasswordResetToken
import app_name.core.model.User
import app_name.core.repository.PasswordResetTokenRepository
import java.time.Instant

@Service
class PasswordResetService(
    private val passwordResetTokenRepository: PasswordResetTokenRepository,
) {

    /**
     * Creates or updates the token for the user, returning the *raw* token.
     * We only store the *hashed* token in the database for security.
     */
    fun generateTokenForUser(user: User): String {
        // 1) Generate a sufficiently random raw token.
        val rawToken = generateSecureRandomToken()

        // 2) Hash the token deterministically (SHA-256).
        val hashedToken = hashTokenDeterministically(rawToken)

        // 3) Set expiry (e.g. 1 hour from now).
        val expiryTime = Instant.now().plusSeconds(3600)

        // 4) Check if there's already a PasswordResetToken record for this user.
        val existingToken = passwordResetTokenRepository.findByUser(user)

        if (existingToken != null) {
            existingToken.hashedToken = hashedToken
            existingToken.expiryDate = expiryTime
            passwordResetTokenRepository.save(existingToken)
        } else {
            val newToken = PasswordResetToken(
                hashedToken = hashedToken,
                user = user,
                expiryDate = expiryTime
            )
            passwordResetTokenRepository.save(newToken)
        }

        // Return the *raw* token so you can email/text it to the user.
        return rawToken
    }

    /**
     * Validate the provided raw token by hashing it (deterministically) and
     * looking up the record. If it's valid (not expired), return the entity;
     * otherwise return null.
     */
    fun validateToken(rawToken: String): PasswordResetToken? {
        val hashedToken = hashTokenDeterministically(rawToken)

        val tokenEntity = passwordResetTokenRepository.findByHashedToken(hashedToken)
            ?: return null  // No matching token in DB

        return if (tokenEntity.expiryDate.isAfter(Instant.now())) {
            tokenEntity
        } else {
            null  // Token has expired
        }
    }

    /**
     * Utility to delete a specific token entity.
     */
    fun deleteToken(tokenEntity: PasswordResetToken) {
        passwordResetTokenRepository.delete(tokenEntity)
    }

    /**
     * Cleanup job: remove all expired tokens from the DB (can be run via a scheduler).
     */
    fun cleanupExpiredTokens() {
        passwordResetTokenRepository.deleteAllByExpiryDateBefore(Instant.now())
    }

}
