package app_name.controller

import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import app_name.common.config.AuthHelper
import app_name.core.dto.user.UserDTO
import app_name.service.UserService
import app_name.core.dto.user.toUserDTO

@RestController
@RequestMapping("/api/user")
class UserController(
    private val userService: UserService,
    private val authHelper: AuthHelper,
) {
    @GetMapping
    fun getUser(): ResponseEntity<UserDTO> {
        val userId = authHelper.getUserId()
        val user = userService.getUser(userId)
        return ResponseEntity.ok(user.toUserDTO())
    }
}

