package app_name.core.repository

import org.springframework.data.jpa.repository.JpaRepository
import app_name.core.model.EmailVerificationToken
import app_name.core.model.User
import java.time.Instant

interface EmailVerificationTokenRepository : JpaRepository<EmailVerificationToken, Long> {
    fun findByHashedToken(hashedToken: String): EmailVerificationToken?
    fun findByUser(user: User): EmailVerificationToken?
    fun deleteAllByExpiryDateBefore(date: Instant)
}