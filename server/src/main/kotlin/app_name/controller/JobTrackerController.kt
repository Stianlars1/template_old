package app_name.controller

import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import app_name.common.config.AuthHelper
import app_name.core.dto.jobTracker.UploadProgress
import app_name.service.jobs.JobTrackerService

@RestController
@RequestMapping("/api/v1/jobs")
class JobTrackerController(
    private val jobTracker: JobTrackerService,
    private val authHelper: AuthHelper,
) {
    @GetMapping("/song-upload/status")
    fun getJobStatus(
    ): ResponseEntity<UploadProgress> {
        val userId = authHelper.getUserId().toString()
        val progress = jobTracker.getJob(userId)
        return if (progress != null) ResponseEntity.ok(progress)
        else ResponseEntity.notFound().build()
    }


}