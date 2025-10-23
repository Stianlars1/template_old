package app_name.controller

import org.slf4j.LoggerFactory
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.multipart.MultipartFile
import app_name.common.config.AuthHelper
import app_name.core.dto.image.ProcessedImageBannerUrl
import app_name.core.dto.image.ProcessedImageUrls
import app_name.service.image.ImageProcessingService

@RestController
@RequestMapping("/api/v1/images")
class ImageController(
    private val imageProcessingService: ImageProcessingService,
    private val authHelper: AuthHelper,
) {
    private val logger = LoggerFactory.getLogger(ImageController::class.java)
    

    @PostMapping("/profile")
    fun uploadProfilePicture(
        @RequestParam("file")
        file: MultipartFile,
    ): ResponseEntity<ProcessedImageUrls> {
        val userId = authHelper.getUserId()
        logger.info("Processing profile picture for user $userId")
        val urls = imageProcessingService.processAndUploadProfilePicture(file, userId)
        return ResponseEntity.ok(urls)
    }


    @PostMapping("/profile/banner")
    fun uploadProfileBanner(
        @RequestParam("file")
        file: MultipartFile,
    ): ResponseEntity<ProcessedImageBannerUrl> {
        val userId = authHelper.getUserId()
        logger.info("Processing profile banner for user $userId")
        val urls = imageProcessingService.processAndUploadProfileBanner(file, userId)

        return ResponseEntity.ok(urls)
    }
}