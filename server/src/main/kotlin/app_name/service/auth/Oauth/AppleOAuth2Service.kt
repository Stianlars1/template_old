package app_name.service.auth.Oauth

import com.auth0.jwt.JWT
import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Service

@Service
class AppleOAuth2Service(
    @Value("\${oauth2.apple.client-id}") private val clientId: String
) : OAuth2Service {
    override fun verifyIdToken(token: String): OAuth2UserInfo {
        try {
            val jwt = JWT.decode(token)

            // Verify token is issued by Apple and for your app
            if (jwt.issuer != "https://appleid.apple.com" ||
                jwt.audience.firstOrNull() != clientId) {
                throw IllegalArgumentException("Invalid token")
            }

            return OAuth2UserInfo(
                providerId = jwt.subject,
                email = jwt.getClaim("email").asString(),
                firstName = null, // Apple doesn't provide these in the JWT
                lastName = null,
                displayName = null,
                pictureUrl = null
            )
        } catch (e: Exception) {
            throw IllegalArgumentException("Invalid ID token", e)
        }
    }
}