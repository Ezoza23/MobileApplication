package uz.ttpu.retrofit.domain


sealed class ApiResult<out T> {

    data class Success<T>(
        val data: T
    ) : ApiResult<T>()

    data class NetworkError(
        val message: String
    ) : ApiResult<Nothing>()

    data class HttpError(
        val code: Int
    ) : ApiResult<Nothing>()

    data class UnknownError(
        val message: String
    ) : ApiResult<Nothing>()
}
