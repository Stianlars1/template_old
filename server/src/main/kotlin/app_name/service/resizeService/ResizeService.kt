package app_name.service.resizeService

import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service
import app_name.service.resizeService.resizers.ImageMagickResizer
import app_name.service.resizeService.resizers.JpegResizer
import app_name.service.resizeService.resizers.PngResizer
import app_name.service.resizeService.resizers.WebPResizer
import java.io.File

@Service
class ResizeService {
    private val logger = LoggerFactory.getLogger(ResizeService::class.java)
    private val pngResizer = PngResizer()
    private val jpegResizer = JpegResizer()
    private val webpResizer = WebPResizer()
    private val fallbackResizer = ImageMagickResizer()

    fun resizeImage(
        imageFile: File,
        originalFileName: String,
        format: String,
        width: Int?,
        height: Int?,
        scale: Double?,
        keepAspectRatio: Boolean,
    ): ByteArray {
        logger.info("== Resizing image ==  incoming format: $format")

        return try {
            when (format.lowercase()) {
                "png" ->
                    pngResizer.resizeImage(
                        imageFile,
                        originalFileName,
                        format,
                        width,
                        height,
                        scale,
                        keepAspectRatio,
                    )

                "jpeg",
                "jpg",
                    ->
                    jpegResizer.resizeImage(
                        imageFile,
                        originalFileName,
                        format,
                        width,
                        height,
                        scale,
                        keepAspectRatio,
                    )


                "webp" ->
                    webpResizer.resizeImage(
                        imageFile,
                        originalFileName,
                        format,
                        width,
                        height,
                        scale,
                        keepAspectRatio,
                    )

                else ->
                    fallbackResizer.resizeImage(
                        imageFile,
                        originalFileName,
                        format,
                        width,
                        height,
                        scale,
                        keepAspectRatio,
                    )
            }
        } catch (e: Exception) {
            // Fallback to ImageMagick
            logger.error("Error resizing image with $format, falling back to ImageMagick", e)
            fallbackResizer.resizeImage(
                imageFile,
                originalFileName,
                format,
                width,
                height,
                scale,
                keepAspectRatio,
            )
        }
    }
}
