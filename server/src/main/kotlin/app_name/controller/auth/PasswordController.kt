package app_name.controller.auth

import org.slf4j.LoggerFactory
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import app_name.core.repository.UserRepository
import app_name.core.service.RateLimitService
import app_name.service.mail.MailService
import app_name.service.tokens.PasswordResetService
import app_name.utilities.runAsyncWithLogging
import java.time.Instant


@RestController
@RequestMapping("/api/password")
class PasswordController(
    private val userRepository: UserRepository,
    private val passwordTokenService: PasswordResetService,
    private val mailService: MailService,
    private val passwordEncoder: PasswordEncoder,
    private val rateLimitService: RateLimitService,

    ) {

    @PostMapping("/request-reset")
    fun requestPasswordReset(
        @RequestBody
        request: PasswordResetRequest,
    ): ResponseEntity<Any> {
        val logger = LoggerFactory.getLogger(PasswordController::class.java)
        // Check rate limit first
        val isRateLimitExceeded = rateLimitService.isRateLimitExceeded(request.email)
        if (isRateLimitExceeded) {
            return ResponseEntity
                .status(HttpStatus.TOO_MANY_REQUESTS)
                .body("Too many reset attempts. Please try again in an hour.")
        }

        val user = userRepository.findByEmail(request.email)
            ?: return ResponseEntity.badRequest().body("Email address not found.")

        // Generate token & send email
        val rawToken = passwordTokenService.generateTokenForUser(user)

        runAsyncWithLogging(
            logger,
            "Failed to send welcome email"
        ) {
            mailService.sendPasswordResetEmail(user, rawToken)
        }


        return ResponseEntity.ok("A password reset link has been sent to your email.")
    }

    @PostMapping("/perform-reset")
    fun performPasswordReset(
        @RequestBody
        request: PasswordPerformReset,
    ): ResponseEntity<Any> {
        val tokenEntity = passwordTokenService.validateToken(request.token)
            ?: return ResponseEntity.badRequest().body("Invalid token.")

        // Optional: check if token is expired again (validateToken does it, but double-check if you like)
        if (tokenEntity.expiryDate.isBefore(Instant.now())) {
            return ResponseEntity.badRequest().body("Token has expired.")
        }

        // Do not allow same password reuse
        if (passwordEncoder.matches(request.newPassword, tokenEntity.user.password)) {
            return ResponseEntity.badRequest().body("You cannot use the same password.")
        }

        // Everything is valid => update user’s password
        val user = tokenEntity.user
        user.password = passwordEncoder.encode(request.newPassword)
        userRepository.save(user)

        // Delete token so it cannot be reused
        passwordTokenService.deleteToken(tokenEntity)

        return ResponseEntity.ok("Your password has been successfully reset.")
    }
}


data class PasswordResetRequest(val email: String)
data class PasswordPerformReset(val token: String, val newPassword: String)