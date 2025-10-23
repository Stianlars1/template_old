package app_name.common.exception

import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ControllerAdvice
import org.springframework.web.bind.annotation.ExceptionHandler
import app_name.service.image.FileTooLargeException
import app_name.service.image.ImageValidationException
import app_name.service.image.InvalidFileTypeException
import app_name.service.image.InvalidImageDimensionsException
import java.time.Instant

@ControllerAdvice
class GlobalExceptionHandler {

    @ExceptionHandler(IllegalArgumentException::class)
    fun handleIllegalArgument(ex: IllegalArgumentException): ResponseEntity<ErrorResponse> {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ErrorResponse(message = ex.message ?: "Bad request"))
    }


    @ExceptionHandler(Exception::class)
    fun handleGeneral(ex: Exception): ResponseEntity<ErrorResponse> {
        // Add logging to see the actual error
        println("Unexpected error: ${ex.message}")
        ex.printStackTrace()  // This will print the full stack trace

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
            ErrorResponse(
                message = "An unexpected error occurred: ${ex.message}", timestamp = Instant.now()
            )
        )
    }

    @ExceptionHandler(InvalidImageDimensionsException::class)
    fun handleInvalidDimensions(e: InvalidImageDimensionsException): ResponseEntity<ErrorResponse> {
        return ResponseEntity.badRequest().body(
            ErrorResponse(
                message = e.message ?: "Invalid image dimensions"
            )
        )
    }

    @ExceptionHandler(InvalidFileTypeException::class)
    fun handleInvalidFileType(e: InvalidFileTypeException): ResponseEntity<ErrorResponse> {
        return ResponseEntity.badRequest().body(
            ErrorResponse(
                message = e.message ?: "Invalid file type"
            )
        )
    }

    @ExceptionHandler(FileTooLargeException::class)
    fun handleFileTooLarge(e: FileTooLargeException): ResponseEntity<ErrorResponse> {
        return ResponseEntity.badRequest().body(
            ErrorResponse(
                message = e.message ?: "File is too large"
            )
        )
    }

    @ExceptionHandler(ImageValidationException::class)
    fun handleImageValidation(e: ImageValidationException): ResponseEntity<ErrorResponse> {
        return ResponseEntity.badRequest().body(
            ErrorResponse(
                message = e.message ?: "Image validation failed"
            )
        )
    }

}

data class ErrorResponse(
    val message: String,
    val timestamp: Instant = Instant.now(),
)