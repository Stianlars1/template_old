package app_name.service.jobs

import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service
import app_name.core.dto.jobTracker.UploadProgress
import app_name.core.dto.jobTracker.UploadStage
import app_name.core.dto.jobTracker.UploadStatus
import java.util.concurrent.ConcurrentHashMap

@Service
class JobTrackerService {
    private val jobs = ConcurrentHashMap<String, UploadProgress>()
    private val logger = LoggerFactory.getLogger(JobTrackerService::class.java)

    fun createJob(userId: String) {
        jobs[userId] = UploadProgress(
            jobId = userId,
            stage = UploadStage.VALIDATING,
            progress = 0,
            status = UploadStatus.IN_PROGRESS
        )
        logger.info("Job ID=$userId created")
    }

    fun updateJob(jobId: String, stage: UploadStage, progress: Int, message: String? = null) {
        jobs[jobId] = UploadProgress(
            jobId = jobId,
            stage = stage,
            progress = progress,
            status = UploadStatus.IN_PROGRESS,
            message = message
        )
        logger.info("Job ID=$jobId updated to stage=$stage, progress=$progress%")

    }


    fun completeJob(jobId: String, completeMessage: String? = null) {
        logger.info("Job ID=$jobId completed")
        jobs[jobId] = jobs[jobId]?.copy(
            stage = UploadStage.COMPLETED,
            progress = 100,
            status = UploadStatus.COMPLETED,
            message = completeMessage
        ) ?: return
    }

    fun failJob(jobId: String, message: String) {
        logger.error("Job ID=$jobId failed: $message")
        jobs[jobId] = jobs[jobId]?.copy(
            status = UploadStatus.FAILED,
            message = message
        ) ?: return
    }


    fun getJob(jobId: String): UploadProgress? = jobs[jobId]
}