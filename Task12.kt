@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    @Singleton
    fun provideOkHttpClient(): OkHttpClient {
        println("Created OkHttpClient")

        return OkHttpClient.Builder()
            .build()
    }

    @Provides
    @Singleton
    fun provideRetrofit(
        client: OkHttpClient
    ): Retrofit {
        println("Created Retrofit")

        return Retrofit.Builder()
            .baseUrl("https://api.github.com/")
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Provides
    @Singleton
    fun provideGitHubService(
        retrofit: Retrofit
    ): GitHubService {
        println("Created GitHubService")

        return retrofit.create(GitHubService::class.java)
    }
}

interface GitHubService {

    @GET("users")
    suspend fun getUsers(): List<GitHubUser>
}

class GitHubRepository @Inject constructor(
    private val api: GitHubService
) {

    suspend fun getUsers(): List<GitHubUser> {
        return api.getUsers()
    }
}

@HiltViewModel
class GitHubViewModel @Inject constructor(
    private val repository: GitHubRepository
) : ViewModel()

//# Hilt NetworkModule
//
//- Created NetworkModule with @Provides and @Singleton.
//- Provided OkHttpClient, Retrofit and GitHubService.
//- Deleted ApiInstance.
//- Migrated callers to constructor injection.
//
//## Logcat results
//
//Created OkHttpClient: 1 time
//Created Retrofit: 1 time
//Created GitHubService: 1 time
//
//## Conclusion
//
//Retrofit and OkHttpClient are third-party classes, so we cannot add @Inject constructors to them. @Provides tells Hilt how to create these objects. @Singleton ensures the same instances are reused across the application.