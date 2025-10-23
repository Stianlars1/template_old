package app_name.service.auth.Oauth

data class OAuth2UserInfo(
    val providerId: String,
    val email: String,
    val firstName: String?,
    val lastName: String?,
    val displayName: String?,
    val pictureUrl: String?
)
