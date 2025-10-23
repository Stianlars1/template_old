package app_name.core.model

import jakarta.persistence.*
import app_name.core.model.enums.OAuthProvider
import java.time.Instant

@Entity
@Table(name = "oauth_connections")
data class OAuthConnection(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    var user: User,

    @Enumerated(EnumType.STRING)
    val provider: OAuthProvider,

    val providerUserId: String,
    val email: String,
    val createdAt: Instant = Instant.now(),
)
