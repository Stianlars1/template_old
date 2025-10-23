package app_name.service

import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service
import org.springframework.web.server.ResponseStatusException
import app_name.core.model.User
import app_name.core.repository.UserRepository

@Service
class UserService(
    private val userRepository: UserRepository,
) {
    fun getUser(id: Long): User {
        return userRepository.findById(id).orElseThrow {
            ResponseStatusException(HttpStatus.NOT_FOUND, "User not found")
        }
    }
}