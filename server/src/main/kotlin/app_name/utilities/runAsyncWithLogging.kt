package app_name.utilities

import org.slf4j.Logger
import java.util.concurrent.CompletableFuture

/**
 * Runs a task asynchronously with error logging
 *
 * @param logger Logger instance for error logging
 * @param errorMessage Custom error message for logging
 * @param task The task to run asynchronously
 */
fun runAsyncWithLogging(
    logger: Logger,
    errorMessage: String = "Async task failed",
    task: () -> Unit,
) {
    CompletableFuture.runAsync {
        try {
            task()
        } catch (ex: Exception) {
            logger.error(errorMessage, ex)
        }
    }
}

// Example usage:
// runAsyncWithLogging(logger, "Failed to send email") {
//     mailSender.send(message)
// }