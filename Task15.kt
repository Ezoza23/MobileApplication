import javax.inject.Qualifier

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class BaseUrl

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class IoDispatcher

@Module
@InstallIn(SingletonComponent::class)
object DispatcherModule {

    @Provides
    @IoDispatcher
    fun provideIoDispatcher(): CoroutineDispatcher {
        return Dispatchers.IO
    }

    @Provides
    @BaseUrl
    fun provideBaseUrl(): String {
        return "https://api.github.com/"
    }
}

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    @Singleton
    fun provideRetrofit(
        client: OkHttpClient,
        @BaseUrl baseUrl: String
    ): Retrofit {
        println("Created Retrofit")

        return Retrofit.Builder()
            .baseUrl(baseUrl)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Provides
    @Singleton
    fun provideGitHubService(
        retrofit: Retrofit
    ): GitHubService {
        return retrofit.create(GitHubService::class.java)
    }
}

class GitHubRepository @Inject constructor(
    private val api: GitHubService,
    @IoDispatcher private val ioDispatcher: CoroutineDispatcher
) {

    suspend fun getUsers(): List<GitHubUser> {
        return withContext(ioDispatcher) {
            api.getUsers()
        }
    }
}

class FakeGitHubService : GitHubService {

    override suspend fun getUsers(): List<GitHubUser> {
        return emptyList()
    }
}

//# Qualifiers and Dispatcher Injection
//
//- Created @BaseUrl qualifier for the API URL.
//- Created @IoDispatcher qualifier for Dispatchers.IO.
//- Provided both dependencies through DispatcherModule.
//- Used the injected URL in NetworkModule.
//- Used withContext(ioDispatcher) in GitHubRepository.
//
//## Testing
//
//Created FakeGitHubService and passed StandardTestDispatcher
//to GitHubRepository.
//
//The JVM test runs without an emulator or Android classes.
//
//## Conclusion
//
//Injecting dispatchers and configuration values makes code
//easier to test because we can replace real dependencies with
//test versions.