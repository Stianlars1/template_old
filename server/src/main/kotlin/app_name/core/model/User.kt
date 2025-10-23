package app_name.core.model

import jakarta.persistence.*
import app_name.core.model.enums.AccountStatus
import app_name.core.model.enums.UserRole
import java.time.Instant

@Entity
@Table(name = "users")
data class User(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    // Basic Info
    @Column(unique = true)
    val email: String,
    var password: String?, // Nullable for OAuth-only users
    @Column(unique = true)
    val username: String,
    val firstName: String,
    val lastName: String,
    val displayName: String,

    // Profile Info
    val bio: String? = null,
    val location: String? = null,
    val website: String? = null,

    // Media
    var profilePictureOriginal: String? = null,
    var profilePictureThumbnail: String? = null,
    val profileBanner: String? = null,

    // Social Stats (from your original, keeping your original names for compatibility)
    var followers: Int = 0,
    var following: Int = 0,


    // Status & Role (from your original)
    @Enumerated(EnumType.STRING)
    val role: UserRole = UserRole.USER,
    @Enumerated(EnumType.STRING)
    val status: AccountStatus = AccountStatus.UNVERIFIED,

    // Verification (from your original)
    var emailVerified: Boolean = false,

    // OAuth (from your original)
    @OneToMany(mappedBy = "user", cascade = [CascadeType.ALL], orphanRemoval = true)
    val oauthConnections: MutableList<OAuthConnection> = mutableListOf(),

    val soundcloudUrl: String? = null,
    val instagramUrl: String? = null,
    val twitterUrl: String? = null,
    val youtubeUrl: String? = null,

    // New Relationships
    @ManyToMany
    @JoinTable(
        name = "user_followers",
        joinColumns = [JoinColumn(name = "user_id")],
        inverseJoinColumns = [JoinColumn(name = "follower_id")]
    )
    val followersList: MutableSet<User> = mutableSetOf(),

    @ManyToMany(mappedBy = "followersList")
    val followingList: MutableSet<User> = mutableSetOf(),

    // New Premium Features
    var isPremium: Boolean = false,
    var premiumExpiresAt: Instant? = null,

    // New Preferences
    var emailNotificationsEnabled: Boolean = true,
    var pushNotificationsEnabled: Boolean = true,


    // Activity Tracking
    val lastLoginAt: Instant? = null,
    val lastActivityAt: Instant? = null,

    // Timestamps (from your original)
    val createdAt: Instant = Instant.now(),
    var updatedAt: Instant = Instant.now(),
    var deletedAt: Instant? = null,
)
