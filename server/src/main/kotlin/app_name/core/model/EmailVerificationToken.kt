package app_name.core.model

import jakarta.persistence.*
import java.time.Instant

@Entity
@Table(name = "email_verification_tokens")
class EmailVerificationToken(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @Column(nullable = false, unique = true)
    var hashedToken: String,

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(nullable = false, name = "user_id")
    val user: User,

    @Column(nullable = false)
    var expiryDate: Instant,

    @Column(nullable = false)
    var isVerified: Boolean = false,
)