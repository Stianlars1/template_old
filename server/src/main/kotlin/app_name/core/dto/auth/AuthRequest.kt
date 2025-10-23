package app_name.core.dto.auth

import app_name.core.model.enums.AccountStatus
import app_name.core.model.enums.UserRole


data class RegisterRequest(
    val email: String,
    val password: String,
    val username: String,
    val firstName: String,
    val lastName: String,
    val displayName: String,
)

data class LoginRequest(
    val email: String,
    val password: String,
)

data class AuthResponse(
    val accessToken: String,
    val refreshToken: String,
    val user: AuthUserDTO,
)

data class AuthUserDTO(
    val id: Long?,
    val email: String,
    val username: String,
    val displayName: String,
    val role: UserRole,
    val status: AccountStatus,
)

data class RefreshTokenRequest(
    val refreshToken: String,
)

data class RecaptchaVerificationRequest(
    val token: String,
)

data class RecaptchaVerificationResponse(
    val success: Boolean,
    val score: Double? = null,
    val error: String? = null,
)


data class OAuth2SignInRequest(
    val idToken: String,
)