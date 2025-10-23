package app_name.common.config

import app_name.service.auth.JwtService
import jakarta.servlet.FilterChain
import jakarta.servlet.http.HttpServletRequest
import jakarta.servlet.http.HttpServletResponse
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.core.authority.SimpleGrantedAuthority
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.stereotype.Component
import org.springframework.web.filter.OncePerRequestFilter

@Component
class JwtAuthenticationFilter(
    private val jwtService: JwtService,
) : OncePerRequestFilter() {

    override fun doFilterInternal(
        request: HttpServletRequest,
        response: HttpServletResponse,
        filterChain: FilterChain,
    ) {
        val authHeader = request.getHeader("Authorization")

        if (authHeader.doesNotContainBearerToken()) {
            filterChain.doFilter(request, response)
            return
        }

        try {
            val jwt = authHeader.extractTokenValue()

            if (!jwtService.validateToken(jwt)) {
                response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Invalid token")
                return
            }

            val userId = jwtService.getUserIdFromToken(jwt)
            val authentication = UsernamePasswordAuthenticationToken(
                userId, null, listOf(SimpleGrantedAuthority("ROLE_USER")) // Add a default role
            )


            SecurityContextHolder.getContext().authentication = authentication


            filterChain.doFilter(request, response)

        } catch (e: Exception) {
            println("Error message: ${e.message}")
            e.printStackTrace()
            response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Invalid JWT token: ${e.message}")
        }
    }

    private fun String?.doesNotContainBearerToken(): Boolean {
        val result = this == null || !this.startsWith("Bearer ")
        return result
    }

    private fun String.extractTokenValue(): String = this.substringAfter("Bearer ")
}