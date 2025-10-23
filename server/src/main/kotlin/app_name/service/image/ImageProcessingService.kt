package app_name.service.image

import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service
import org.springframework.web.multipart.MultipartFile
import app_name.core.dto.image.ProcessedImageBannerUrl
import app_name.core.dto.image.ProcessedImageUrls
import app_name.core.service.storage.FileType
import app_name.core.service.storage.S3Service
import app_name.service.jobs.JobTrackerService
import app_name.service.resizeService.ResizeService
import app_name.utilities.createMultipartFile
import java.io.File

@Service
class ImageProcessingService(
    private val s3Service: S3Service,
    private val resizeService: ResizeService,
    private val jobTracker: JobTrackerService,

    ) {
    private val logger = LoggerFactory.getLogger(ImageProcessingService::class.java)

    fun processAndUploadProfilePicture(
        file: MultipartFile,
        userId: Long,
    ): ProcessedImageUrls {
        validateImage(file, minWidth = 1000, minHeight = 1000)


        val tempFile = createTempFile(file)

        try {
            // Original (1000x1000)
            val originalBytes = resizeService.resizeImage(
                imageFile = tempFile,
                originalFileName = file.originalFilename ?: "profile.jpg",
                format = getFileExtension(file.originalFilename),
                width = 1000,
                height = 1000,
                scale = null,
                keepAspectRatio = true
            )
            val originalUrl = s3Service.uploadFile(
                createMultipartFile(originalBytes, file),
                FileType.PROFILE_ORIGINAL,
                userId,
            )

            // Thumbnail (150x150)
            val thumbnailBytes = resizeService.resizeImage(
                imageFile = tempFile,
                originalFileName = file.originalFilename ?: "profile.jpg",
                format = getFileExtension(file.originalFilename),
                width = 150,
                height = 150,
                scale = null,
                keepAspectRatio = true
            )
            val thumbnailUrl = s3Service.uploadFile(
                createMultipartFile(thumbnailBytes, file),
                FileType.PROFILE_THUMBNAIL,
                userId,
            )

            return ProcessedImageUrls(originalUrl, thumbnail = thumbnailUrl)
        } finally {
            tempFile.delete()
        }
    }

    fun processAndUploadProfileBanner(
        file: MultipartFile,
        userId: Long,
    ): ProcessedImageBannerUrl {
        validateImage(file, minWidth = 1240, minHeight = 260)


        val tempFile = createTempFile(file)

        try {
            // Original (1000x1000)
            val originalBytes = resizeService.resizeImage(
                imageFile = tempFile,
                originalFileName = file.originalFilename ?: "banner.jpg",
                format = getFileExtension(file.originalFilename),
                width = 1240,
                height = 260,
                scale = null,
                keepAspectRatio = true
            )
            val originalUrl = s3Service.uploadFile(
                createMultipartFile(originalBytes, file),
                FileType.PROFILE_BANNER,
                userId,
            )



            return ProcessedImageBannerUrl(originalUrl)
        } finally {
            tempFile.delete()
        }
    }


    /**
     * Creates a temporary file from MultipartFile.
     */
    private fun createTempFile(file: MultipartFile): File {
        val tempFile = File.createTempFile("cover-upload-", getFileExtension(file.originalFilename))
        file.transferTo(tempFile)
        return tempFile
    }

    /**
     * Extracts file extension from filename.
     */
    private fun getFileExtension(filename: String?): String {
        return filename?.substringAfterLast('.', "jpg") ?: "jpg"
    }


}

