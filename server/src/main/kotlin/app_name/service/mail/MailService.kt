package app_name.service.mail

import goodbyeUserHTMLgenerator
import org.slf4j.LoggerFactory
import org.springframework.mail.javamail.JavaMailSender
import org.springframework.mail.javamail.MimeMessageHelper
import org.springframework.stereotype.Service
import resetPasswordHTMLgenerator
import app_name.core.model.User
import app_name.utilities.URL_RESET_PASSWORD
import app_name.utilities.URL_VERIFICATION
import app_name.utilities.postMail
import app_name.utilities.runAsyncWithLogging
import verifyEmailHTMLgenerator
import welcomeUserHTMLgenerator
import welcomeUserV2HTMLgenerator
import java.util.concurrent.CompletableFuture
import java.util.concurrent.TimeUnit
import java.util.concurrent.TimeoutException

@Service
class MailService(
    private val mailSender: JavaMailSender,
) {
    val logger = LoggerFactory.getLogger(MailService::class.java)

    /**
     * Sends the password reset email.
     * The resetUrl should include the *raw* token as a query param
     * so the user can confirm their identity.
     */
    fun sendPasswordResetEmail(user: User, rawToken: String): String {
        val subject = "🔑 Reset Your Password (Sonio)"
        val htmlContent = buildResetPasswordEmailHtml(rawToken)

        return try {
            val message = mailSender.createMimeMessage()
            val helper = MimeMessageHelper(message, true)
            helper.setTo(user.email)
            helper.setFrom(postMail)
            helper.setSubject(subject)
            helper.setText(htmlContent, true)
            mailSender.send(message)
            logger.info("Password reset email sent successfully to ${user.email}")
            "Password reset email sent successfully to ${user.email}"
        } catch (ex: Exception) {
            logger.error("Failed to send password reset email to ${user.email}", ex)
            throw RuntimeException("Error sending email: ${ex.message}", ex)
        }
    }

    /**
     * Sends a welcome email with verification link to newly registered users.
     */
    fun sendWelcomeEmail(user: User, verificationToken: String): String {
        val subject = "👋 Welcome to Sonio.fm!"
        val verificationUrl = "${URL_VERIFICATION}/email/$verificationToken"
        val htmlContent = welcomeUserV2HTMLgenerator(user.firstName, verificationUrl)

        return try {
            val message = mailSender.createMimeMessage()
            val helper = MimeMessageHelper(message, true)

            helper.setTo(user.email)
            helper.setFrom(postMail)
            helper.setSubject(subject)
            helper.setText(htmlContent, true)

            // Use CompletableFuture with timeout
            CompletableFuture.supplyAsync {
                mailSender.send(message)
                "Welcome email sent successfully to ${user.email}"
            }.get(10, TimeUnit.SECONDS) // Set 10 second timeout
        } catch (ex: TimeoutException) {
            logger.error("Timeout sending welcome email to ${user.email}", ex)
            "Email sending timed out, but user was created successfully"
        } catch (ex: Exception) {
            logger.error("Failed to send welcome email to ${user.email}", ex)
            "Email sending failed, but user was created successfully"
        }
    }

    /**
     * Sends a welcome email with verification link to newly registered users.
     */
    fun resendVerificationEmail(user: User, verificationToken: String): Unit {
        val subject = "👋 Verify your Sonio Account"
        val verificationUrl = "${URL_VERIFICATION}/email/$verificationToken"
        val resendUrl = "${URL_VERIFICATION}/email/resend?email=${user.email}"
        val htmlContent = verifyEmailHTMLgenerator(user.firstName, verificationUrl, resendUrl)


        return runAsyncWithLogging(
            logger,
            "Failed to send welcome email"
        ) {

            try {
                val message = mailSender.createMimeMessage()
                val helper = MimeMessageHelper(message, true)

                helper.setTo(user.email)
                helper.setFrom(postMail)
                helper.setSubject(subject)
                helper.setText(htmlContent, true)

                // Use CompletableFuture with timeout
                CompletableFuture.supplyAsync {
                    mailSender.send(message)
                    "Welcome email sent successfully to ${user.email}"
                }.get(10, TimeUnit.SECONDS) // Set 10 second timeout
            } catch (ex: TimeoutException) {
                logger.error("Timeout sending welcome email to ${user.email}", ex)
                "Email sending timed out, but user was created successfully"
            } catch (ex: Exception) {
                logger.error("Failed to send welcome email to ${user.email}", ex)
                "Email sending failed, but user was created successfully"
            }
        }

    }


    /**
     * Sends a goodbye email to users who have deleted their accounts.
     */
    fun sendGoodbyeEmail(user: User): String {
        val subject = "👋 Goodbye from Sonio.fm"
        val htmlContent = buildGoodbyeUserEmailHtml(user.firstName)

        return try {
            val message = mailSender.createMimeMessage()
            val helper = MimeMessageHelper(message, true)
            helper.setTo(user.email)
            helper.setFrom(postMail)
            helper.setSubject(subject)
            helper.setText(htmlContent, true)
            mailSender.send(message)
            "Goodbye email sent successfully to ${user.email}"
        } catch (ex: Exception) {
            "Error sending email: ${ex.message}"
        }
    }

    private fun buildResetPasswordEmailHtml(token: String): String {
        val resetUrl = "${URL_RESET_PASSWORD}$token"
        return resetPasswordHTMLgenerator(resetUrl)
    }

    private fun buildGoodbyeUserEmailHtml(firstName: String): String {
        return goodbyeUserHTMLgenerator(firstName)
    }

    private fun buildWelcomeUserEmailHtml(firstName: String): String {
        return welcomeUserHTMLgenerator(firstName)
    }
}