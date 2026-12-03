package uz.ttpu.retrofit.data


import uz.ttpu.retrofit.data.User
import uz.ttpu.retrofit.data.ApiInstance
import uz.ttpu.retrofit.data.GitHubService
import uz.ttpu.retrofit.data.ApiResult
import uz.ttpu.retrofit.data.safeApiCall

class GitHubRepository {

    private val api = ApiInstance.createService(
        GitHubService::class.java
    )

    suspend fun getUsers(): ApiResult<List<User>> {
        return safeApiCall {
            api.users(5)
        }
    }

    suspend fun getUser(login: String): ApiResult<User> {
        return safeApiCall {
            api.user(login)
        }
    }
}