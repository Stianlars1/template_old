package app_name.common.exception

import org.slf4j.LoggerFactory
import org.springframework.aop.interceptor.AsyncUncaughtExceptionHandler
import org.springframework.context.annotation.Configuration
import org.springframework.scheduling.annotation.AsyncConfigurer

@Configuration
class AsyncExceptionHandler : AsyncConfigurer {
    private val logger = LoggerFactory.getLogger(AsyncExceptionHandler::class.java)

    override fun getAsyncUncaughtExceptionHandler(): AsyncUncaughtExceptionHandler {
        return AsyncUncaughtExceptionHandler { ex, method, params ->
            logger.error("\nUncaught async error in method: ${method.name}", ex)

        }
    }
}