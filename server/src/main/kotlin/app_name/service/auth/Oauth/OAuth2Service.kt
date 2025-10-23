package app_name.service.auth.Oauth

interface OAuth2Service {
    fun verifyIdToken(token: String): OAuth2UserInfo
}