package app_name.controller.auth

import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import app_name.core.repository.UserRepository
import app_name.service.mail.MailService
import app_name.service.tokens.EmailVerificationService

@RestController
@RequestMapping("/api/verify")
class EmailVerificationController(
    private val emailVerificationService: EmailVerificationService,
    private val mailService: MailService,
    private val userRepository: UserRepository,
) {
    @GetMapping("/email/{token}")
    fun verifyEmail(
        @PathVariable
        token: String,
    ): ResponseEntity<Any> {
        val isVerified = emailVerificationService.verifyEmail(token)

        return if (isVerified) {
            ResponseEntity.ok("Email verified successfully!")
        } else {
            ResponseEntity.badRequest().body("Invalid or expired verification link.")
        }
    }

    @PostMapping("/resend")
    fun resendVerification(
        @RequestBody
        request: ResendVerificationRequest,
    ): ResponseEntity<Any> {
        val user = userRepository.findByEmail(request.email)
            ?: return ResponseEntity.badRequest().body("Email address not found.")

        if (user.emailVerified) {
            return ResponseEntity.badRequest().body("Email is already verified.")
        }

        val newToken = emailVerificationService.generateTokenForUser(user)
        mailService.resendVerificationEmail(user, newToken)

        return ResponseEntity.ok("A new verification email has been sent.")
    }
}

data class ResendVerificationRequest(val email: String)