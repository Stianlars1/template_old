package app_name.common.config

import org.springframework.http.HttpStatus
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.stereotype.Component
import org.springframework.web.server.ResponseStatusException

@Component
class AuthHelper {
    fun getUserId(): Long {
        return try {
            val authentication = SecurityContextHolder.getContext().authentication
            authentication?.principal as? Long
                ?: throw ResponseStatusException(HttpStatus.UNAUTHORIZED, "User not authenticated")
        } catch (e: Exception) {
            throw ResponseStatusException(HttpStatus.UNAUTHORIZED, "Failed to extract user ID")
        }
    }
}

