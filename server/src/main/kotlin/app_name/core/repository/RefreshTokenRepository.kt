package app_name.core.repository

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import app_name.core.model.RefreshToken
import app_name.core.model.User
import java.time.Instant
import java.util.*

@Repository
interface RefreshTokenRepository : JpaRepository<RefreshToken, UUID> {
    fun findByToken(token: String): RefreshToken?
    fun findByUserAndRevoked(user: User, revoked: Boolean): List<RefreshToken>

    fun deleteByExpiresAtBefore(date: Instant) // scheduled cleanup job
}