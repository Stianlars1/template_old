package app_name.service.auth.Oauth

import com.google.api.client.googleapis.auth.oauth2.GoogleIdTokenVerifier
import com.google.api.client.http.javanet.NetHttpTransport
import com.google.api.client.json.gson.GsonFactory
import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Service

@Service
class GoogleOAuth2Service(
    @Value("\${oauth2.google.client-id}")
    private val clientId: String,
) : OAuth2Service {
    private val verifier = GoogleIdTokenVerifier.Builder(NetHttpTransport(), GsonFactory())
        .setAudience(listOf(clientId))
        .build()

    override fun verifyIdToken(token: String): OAuth2UserInfo {
        val idToken = verifier.verify(token) ?: throw IllegalArgumentException("Invalid ID token")
        val payload = idToken.payload
        val userInfo = OAuth2UserInfo(
            providerId = payload.subject,
            email = payload.email,
            firstName = payload["given_name"] as? String,
            lastName = payload["family_name"] as? String,
            displayName = payload["name"] as? String,
            pictureUrl = payload["picture"] as? String
        )
        return userInfo
    }
}