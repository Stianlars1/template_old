package app_name.core.model

import jakarta.persistence.*
import java.time.Instant

@Entity
@Table(name = "password_reset_tokens")
class PasswordResetToken(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    // Store hashed tokens here, not the raw ones
    @Column(nullable = false, unique = true)
    var hashedToken: String,

    // One-to-one relationship with user
    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(nullable = false, name = "user_id", unique = true)
    var user: User,

    @Column(nullable = false)
    var expiryDate: Instant,
)