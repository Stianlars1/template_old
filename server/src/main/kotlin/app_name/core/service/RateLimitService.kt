package app_name.core.service

import org.springframework.stereotype.Service
import java.time.Instant
import java.util.concurrent.ConcurrentHashMap

@Service
class RateLimitService {
    private val requestCounts = ConcurrentHashMap<String, Int>()
    private val lastResetTime = ConcurrentHashMap<String, Instant>()

    fun isRateLimitExceeded(email: String, maxAttempts: Int = 3): Boolean {
        val now = Instant.now()
        val lastReset = lastResetTime.getOrDefault(email, now.minusSeconds(3600))

        if (now.isAfter(lastReset.plusSeconds(3600))) {
            requestCounts[email] = 1
            lastResetTime[email] = now
            return false
        }

        val count = requestCounts.getOrDefault(email, 0)
        if (count >= maxAttempts) return true

        requestCounts[email] = count + 1
        return false
    }
}