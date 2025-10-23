package app_name.core.repository

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import app_name.core.model.OAuthConnection
import app_name.core.model.enums.OAuthProvider
import java.util.*

@Repository
interface OAuthConnectionRepository : JpaRepository<OAuthConnection, UUID> {
    fun findByProviderAndProviderUserId(provider: OAuthProvider, providerUserId: String): OAuthConnection?
}