package app_name.core.dto.jobTracker


data class UploadProgress(
    val jobId: String,
    val stage: UploadStage,
    val progress: Int,
    val status: UploadStatus,
    val message: String? = null,
)

enum class UploadStage {
    VALIDATING, GENERATING_WAVEFORM, UPLOADING_WAVEFORM, UPLOADING_ORIGINAL, COMPRESSING, UPLOADING_COMPRESSED, PROCESSING_ORIGINAL, PROCESSING_MEDIUM, PROCESSING_THUMBNAIL, COMPLETED

}


enum class UploadStatus {
    IN_PROGRESS, COMPLETED, FAILED
}