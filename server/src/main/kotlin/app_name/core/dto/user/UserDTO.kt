package app_name.core.dto.user

import app_name.core.model.User

data class UserDTO(
    val id: Long?,
    val email: String,
    val username: String,
    val firstName: String,
    val lastName: String,
    val displayName: String,
    val role: String,
    val status: String,
    val emailVerified: Boolean,
    val profilePictureOriginal: String?,
    val profilePictureThumbnail: String?,
    val createdAt: String,
    val updatedAt: String,
)



fun User.toUserDTO() = UserDTO(
    id = id,
    email = email,
    username = username,
    firstName = firstName,
    lastName = lastName,
    displayName = displayName,
    role = role.toString(),
    status = status.toString(),
    emailVerified = emailVerified,
    profilePictureOriginal = profilePictureOriginal,
    profilePictureThumbnail = profilePictureThumbnail,
    createdAt = createdAt.toString(),
    updatedAt = updatedAt.toString()
)