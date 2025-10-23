package app_name.core.dto.image

data class ProcessedImageUrls(
    val original: String,
    val medium: String? = null,
    val thumbnail: String? = null,
)

data class ProcessedImageBannerUrl(
    val banner: String,
)
