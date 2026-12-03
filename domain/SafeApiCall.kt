package uz.ttpu.retrofit.domain


import java.io.IOException
import retrofit2.HttpException

suspend fun <T> safeApiCall(
    apiCall: suspend () -> T
): ApiResult<T> {

    return try {

        val result = apiCall()

        ApiResult.Success(result)

    } catch (e: IOException) {

        ApiResult.NetworkError("No network")

    } catch (e: HttpException) {

        ApiResult.HttpError(e.code())

    } catch (e: Exception) {

        ApiResult.UnknownError(
            e.message ?: "Unknown error"
        )
    }
}