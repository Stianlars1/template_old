package app_name.service.auth


import app_name.core.model.User
import io.jsonwebtoken.Jwts
import io.jsonwebtoken.security.Keys
import org.slf4j.Logger
import org.slf4j.LoggerFactory
import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Service
import java.util.*

@Service
class JwtService(
    @Value("\${jwt.secret}")
    private val jwtSecret: String,
    @Value("\${jwt.access-token-expiration}")
    private val jwtExpiration: Long,
    @Value("\${jwt.refresh-token-expiration}")
    private val refreshExpiration: Long,
) {
    // Initialize key only once
    private val key = Keys.hmacShaKeyFor(jwtSecret.toByteArray())

    // Initialize parser only once for better performance
    private val jwtParser = Jwts.parser().verifyWith(key).build()

    fun generateAccessToken(
        user: User,
        additionalClaims: Map<String, Any> = emptyMap(),
    ): String {
        return Jwts.builder()
            .claims()
            .subject(user.id.toString())
            .add("role", user.role)
            .issuedAt(Date())
            .expiration(Date(System.currentTimeMillis() + jwtExpiration))
            .add(additionalClaims)
            .and()
            .signWith(key)
            .compact()
    }

    fun generateRefreshToken(
        user: User,
    ): String {

        return Jwts.builder()
            .claims()
            .subject(user.id.toString())
            .issuedAt(Date())
            .expiration(Date(System.currentTimeMillis() + refreshExpiration))
            .and()
            .signWith(key)
            .compact()
    }

    /*    fun validateToken(token: String): Boolean {
            return try {
                jwtParser.parseSignedClaims(token)
                true
            } catch (e: Exception) {
                false
            }
        }*/

    val logger: Logger = LoggerFactory.getLogger(JwtService::class.java)

    fun validateToken(token: String): Boolean {
        return try {
            logger.info("Attempting to validate token:")
            logger.info("Token: ${token.take(20)}...")

            val claims = jwtParser.parseSignedClaims(token).payload
            logger.info("Successfully parsed claims: $claims")

            // Check expiration
            val expiration = claims.expiration
            logger.info("Token expiration: $expiration")
            logger.info("Current time: ${Date()}")

            // Check required claims
            logger.info("Subject: ${claims.subject}")
            logger.info("Role: ${claims["role"]}")

            true
        } catch (e: Exception) {
            logger.info("Token validation failed:")
            logger.info("Error type: ${e.javaClass.name}")
            logger.info("Error message: ${e.message}")
            e.printStackTrace()
            false
        }
    }

    fun getUserIdFromToken(token: String): Long {
        return try {
            val claims = jwtParser.parseSignedClaims(token).payload
            claims.subject.toLong()
        } catch (e: Exception) {
            throw IllegalArgumentException("Invalid token")
        }
    }

    // Helper function to extract claims
    fun getClaims(token: String): Map<String, Any> {
        return try {
            jwtParser.parseSignedClaims(token).payload
        } catch (e: Exception) {
            emptyMap()
        }
    }

}