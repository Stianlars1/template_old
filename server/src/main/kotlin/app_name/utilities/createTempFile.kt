package app_name.utilities

import org.springframework.web.multipart.MultipartFile
import java.io.File

fun createMultipartFile(data: ByteArray, originalFile: MultipartFile): MultipartFile {
    return object : MultipartFile {
        override fun getBytes(): ByteArray = data
        override fun getContentType(): String =
            originalFile.contentType ?: "application/octet-stream"

        override fun getInputStream(): java.io.InputStream = data.inputStream()
        override fun getName(): String = originalFile.name
        override fun getOriginalFilename() = originalFile.originalFilename
        override fun isEmpty(): Boolean = data.isEmpty()
        override fun getSize(): Long = data.size.toLong()
        override fun transferTo(dest: File): Unit = dest.writeBytes(data)
    }
}