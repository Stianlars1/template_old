package app_name.common.config

import jakarta.servlet.http.HttpServletResponse
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.http.HttpMethod
import org.springframework.security.config.annotation.web.builders.HttpSecurity
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity
import org.springframework.security.config.http.SessionCreationPolicy
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.security.web.SecurityFilterChain
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter
import org.springframework.web.cors.CorsConfiguration

@Configuration
@EnableWebSecurity
class SecurityConfig(
    private val jwtAuthenticationFilter: JwtAuthenticationFilter,
) {
    @Bean
    fun securityFilterChain(http: HttpSecurity): SecurityFilterChain {
        http
            .cors { cors ->
                cors.configurationSource {
                    CorsConfiguration().apply {
                        // If you need credentials from certain domains
                        allowedOrigins = listOf(
                            "http://localhost:3000",
                            "http://127.0.0.1:3000",
                            "http://localhost:8080",
                            "https://www.sonio.fm",
                            "https://sonio.fm"
                        )

                        allowCredentials = false
                        allowedHeaders = listOf("*")
                        allowedMethods = listOf("*")
                    }
                }
            }
            .csrf { it.disable() }
            .exceptionHandling { ex ->
                ex.accessDeniedHandler { request, response, accessDeniedException ->
                    response.status = HttpServletResponse.SC_FORBIDDEN
                    response.contentType = "application/json"
                    response.writer.write("""{"message":"Access denied by Spring Security"}""")
                }
            }
            .authorizeHttpRequests {
                it
                    // Publicly accessible endpoints
                    .requestMatchers("/error").permitAll()

                    // auth
                    .requestMatchers("/api/auth/**").permitAll()

                    .requestMatchers("/api/verify/**").permitAll()

                    // password reset
                    .requestMatchers(HttpMethod.POST, "/api/password/request-reset").permitAll()
                    .requestMatchers(HttpMethod.POST, "/api/password/perform-reset").permitAll()

                    // File upload endpoints need to be explicitly allowed with multipart
                    .requestMatchers(HttpMethod.POST, "/api/v1/images/**").authenticated()

                    // Protected user endpoints
                    .requestMatchers(HttpMethod.GET, "/api/user/**").authenticated()


                    .anyRequest().authenticated()
            }
            .sessionManagement {
                it.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            }
            .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter::class.java)

        return http.build()
    }

    @Bean
    fun passwordEncoder(): PasswordEncoder = BCryptPasswordEncoder()
}
