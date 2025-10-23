package app_name.service.image

import org.slf4j.LoggerFactory
import org.springframework.web.multipart.MultipartFile
import java.nio.file.Files
import java.nio.file.StandardCopyOption


fun validateImage(file: MultipartFile, minWidth: Int, minHeight: Int) {
    val logger = LoggerFactory.getLogger(ImageProcessingService::class.java)

    // Check content type
    logger.info("Validating image file: ${file.originalFilename}")
    if (file.contentType?.startsWith("image/") != true) {
        throw InvalidFileTypeException("File must be an image")
    }

    // Check file size
    logger.info("Validating image size")
    if (file.size > 10_000_000) { // 10MB
        throw FileTooLargeException("Image size exceeds maximum limit of 10MB")
    }

    // Check dimensions using ImageMagick
    logger.info("Validating image dimensions")
    val tempFile = Files.createTempFile("upload-", ".tmp").toFile()
    try {
        // Save the uploaded file to a temporary location
        logger.info("Saving uploaded file to temporary location: ${tempFile.absolutePath}")
        file.inputStream.use { input ->
            Files.copy(input, tempFile.toPath(), StandardCopyOption.REPLACE_EXISTING)
        }

        // Use ImageMagick's identify command to get dimensions
        logger.info("Running ImageMagick identify command")
        val process = ProcessBuilder(
            "identify", "-format", "%wx%h", tempFile.absolutePath
        ).redirectErrorStream(true).start()

        // Read and parse the output
        val dimensions = process.inputStream.bufferedReader().readText().trim()
        val (width, height) = dimensions.split("x").map { it.toInt() }

        if (width < minWidth || height < minHeight) {
            logger.warn(
                "Image dimensions (${width}x${height}) are too small. " + "Minimum required dimensions are ${minWidth}x${minHeight} pixels."
            )
            throw InvalidImageDimensionsException(
                "Image dimensions (${width}x${height}) are too small. " + "Minimum required dimensions are ${minWidth}x${minHeight} pixels."
            )
        }

        // Ensure the process completes successfully
        if (process.waitFor() != 0) {
            val errorOutput = process.errorStream.bufferedReader().readText()
            throw ImageValidationException("ImageMagick identify failed: $errorOutput") // Now works without cause
        }
    } catch (e: Exception) {
        logger.error("Failed to validate image dimensions", e)
        when (e) {
            is InvalidImageDimensionsException -> throw e
            else -> throw ImageValidationException("Failed to validate image dimensions", e)
        }
    } finally {
        tempFile.delete()
    }
}


