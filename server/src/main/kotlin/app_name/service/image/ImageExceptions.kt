package app_name.service.image


class InvalidFileTypeException(message: String) : RuntimeException(message)
class FileTooLargeException(message: String) : RuntimeException(message)

class InvalidImageDimensionsException(message: String) : RuntimeException(message)

// Modified to make cause optional with a default value of null
class ImageValidationException(message: String, cause: Throwable? = null) : RuntimeException(message, cause)