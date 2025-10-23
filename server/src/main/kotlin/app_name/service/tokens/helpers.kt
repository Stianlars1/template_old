package app_name.service.tokens

import java.security.MessageDigest
import java.security.SecureRandom
import java.util.*


/**
 * Generates a random 256-bit token using SecureRandom.
 * Encoded with URL-safe Base64 (no padding).
 */
public fun generateSecureRandomToken(): String {
    val random = SecureRandom()
    val bytes = ByteArray(32) // 256 bits
    random.nextBytes(bytes)
    return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes)
}

/**
 * Deterministically hash the token with SHA-256 so the same raw token
 * always produces the same hash.
 */
public fun hashTokenDeterministically(token: String): String {
    val digest = MessageDigest.getInstance("SHA-256")
    val hashBytes = digest.digest(token.toByteArray(Charsets.UTF_8))
    // Convert the byte array to a hex string
    return hashBytes.joinToString("") { "%02x".format(it) }
}