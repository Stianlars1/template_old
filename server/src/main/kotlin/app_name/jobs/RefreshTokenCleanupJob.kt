package app_name.jobs

import org.springframework.scheduling.annotation.Scheduled
import org.springframework.stereotype.Component
import app_name.core.repository.RefreshTokenRepository
import java.time.Instant

@Component
class RefreshTokenCleanupJob(
    private val refreshTokenRepository: RefreshTokenRepository,
) {
    @Scheduled(cron = "0 0 * * * *") // Runs every hour
    fun cleanupExpiredTokens() {
        val now = Instant.now()
        try {
            val deletedCount = refreshTokenRepository.deleteByExpiresAtBefore(now)
            println("Cleaned up $deletedCount expired refresh tokens")
        } catch (e: Exception) {
            println("Error cleaning up expired refresh tokens: ${e.message}")
        }
    }
}