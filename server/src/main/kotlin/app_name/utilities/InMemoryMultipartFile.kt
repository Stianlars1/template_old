package app_name.utilities

import org.springframework.web.multipart.MultipartFile
import java.io.File
import java.io.IOException
import java.io.InputStream

/**
 * A simple in-memory implementation of MultipartFile.
 *
 * @param name The name of the parameter in the multipart form.
 * @param originalFilename The original filename in the client's filesystem.
 * @param contentType The content type of the file.
 * @param content The content of the file as a ByteArray.
 */
class InMemoryMultipartFile(
    private val name: String, // Changed to private to encapsulate the property
    private val originalFilename: String?,
    private val contentType: String?,
    private val content: ByteArray,
) : MultipartFile {

    override fun getName(): String = name

    override fun getOriginalFilename(): String? = originalFilename

    override fun getContentType(): String? = contentType

    override fun isEmpty(): Boolean = content.isEmpty()

    override fun getSize(): Long = content.size.toLong()

    override fun getBytes(): ByteArray = content.copyOf()

    override fun getInputStream(): InputStream = content.inputStream()

    override fun transferTo(dest: File) {
        try {
            dest.writeBytes(content)
        } catch (e: IOException) {
            throw IOException("Failed to transfer file to destination: ${e.message}", e)
        }
    }
}
