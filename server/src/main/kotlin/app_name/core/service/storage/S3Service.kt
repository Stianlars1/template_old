package app_name.core.service.storage

import org.slf4j.LoggerFactory
import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Service
import org.springframework.web.multipart.MultipartFile
import software.amazon.awssdk.auth.credentials.AwsBasicCredentials
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider
import software.amazon.awssdk.core.sync.RequestBody
import software.amazon.awssdk.regions.Region
import software.amazon.awssdk.services.s3.S3Client
import software.amazon.awssdk.services.s3.model.DeleteObjectRequest
import software.amazon.awssdk.services.s3.model.PutObjectRequest
import java.io.File
import java.nio.file.Files

@Service
class S3Service(
    @Value("\${aws.s3.access-key}")
    private val accessKey: String,
    @Value("\${aws.s3.secret-key}")
    private val secretKey: String,
    @Value("\${aws.s3.region}")
    private val region: String,
    @Value("\${aws.s3.bucket-name}")
    private val bucketName: String,
) {
    private val s3Client: S3Client
    private val logger = LoggerFactory.getLogger(S3Service::class.java)

    init {
        val credentials = AwsBasicCredentials.create(accessKey, secretKey)
        s3Client = S3Client.builder()
            .region(Region.of(region))
            .credentialsProvider(StaticCredentialsProvider.create(credentials))
            .build()
    }

    fun uploadFile(
        file: File,
        fileType: FileType,
        userId: Long,
        trackId: String? = null,
    ): String {
        val fileKey = generateFileKey(fileType, userId, file.name)

        try {
            val putObjectRequest = PutObjectRequest.builder()
                .bucket(bucketName)
                .key(fileKey)
                .contentType(Files.probeContentType(file.toPath()))
                .build()

            file.inputStream().use { inputStream ->
                s3Client.putObject(
                    putObjectRequest,
                    RequestBody.fromInputStream(inputStream, file.length())
                )
            }

            return generateUrl(fileKey)
        } catch (e: Exception) {
            throw S3UploadException("Failed to upload file to S3", e)
        }
    }

    fun uploadFile(
        file: MultipartFile,
        fileType: FileType,
        userId: Long,
    ): String {
        val fileKey = generateFileKey(fileType, userId, file.originalFilename)

        try {
            val putObjectRequest = PutObjectRequest.builder()
                .bucket(bucketName)
                .key(fileKey)
                .contentType(file.contentType)
                .build()

            s3Client.putObject(
                putObjectRequest,
                RequestBody.fromInputStream(file.inputStream, file.size)
            )

            return generateUrl(fileKey)
        } catch (e: Exception) {
            throw S3UploadException("Failed to upload file to S3", e)
        }
    }

    fun deleteFile(fileKey: String) {
        try {
            val deleteObjectRequest = DeleteObjectRequest.builder()
                .bucket(bucketName)
                .key(fileKey)
                .build()

            s3Client.deleteObject(deleteObjectRequest)
        } catch (e: Exception) {
            throw S3DeleteException("Failed to delete file from S3", e)
        }
    }

    private fun generateUrl(fileKey: String): String {
        return "https://$bucketName.s3.${region}.amazonaws.com/$fileKey"
    }


    private fun generateFileKey(
        fileType: FileType,
        userId: Long,
        originalFilename: String?,
    ): String {
        val extension = originalFilename?.substringAfterLast('.', "")

        return when (fileType) {

            // Profile pictures - both sizes
            FileType.PROFILE_ORIGINAL -> "profiles/$userId/original.$extension"
            FileType.PROFILE_THUMBNAIL -> "profiles/$userId/thumbnail.$extension"

            // Profile banner - 1 size
            FileType.PROFILE_BANNER -> "profiles/$userId/banner.$extension"

        }
    }


}

class S3UploadException(message: String, cause: Throwable) : RuntimeException(message, cause)
class S3DeleteException(message: String, cause: Throwable) : RuntimeException(message, cause)