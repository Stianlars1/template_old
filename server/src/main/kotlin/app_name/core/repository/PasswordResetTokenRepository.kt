package app_name.core.repository

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import app_name.core.model.PasswordResetToken
import app_name.core.model.User
import java.time.Instant

@Repository
interface PasswordResetTokenRepository : JpaRepository<PasswordResetToken, Long> {
    fun findByHashedToken(hashedToken: String): PasswordResetToken?
    fun findByUser(user: User): PasswordResetToken?
    fun deleteAllByExpiryDateBefore(time: Instant)
}