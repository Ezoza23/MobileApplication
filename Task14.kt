@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    @Singleton
    @ApiClient
    fun provideApiClient(): OkHttpClient {
        println("Created API client")

        return OkHttpClient.Builder()
            .callTimeout(10, TimeUnit.SECONDS)
            .build()
    }

    @Provides
    @Singleton
    @DownloadClient
    fun provideDownloadClient(): OkHttpClient {
        println("Created Download client")

        return OkHttpClient.Builder()
            .callTimeout(60, TimeUnit.SECONDS)
            .build()
    }
}
class ApiRepository @Inject constructor(
    @ApiClient private val client: OkHttpClient
)

class DownloadRepository @Inject constructor(
    @DownloadClient private val client: OkHttpClient
)

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class ApiClient

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class DownloadClient

//# Hilt Qualifiers
//
//Created two OkHttpClient instances:
//- API client: 10 seconds timeout.
//- Download client: 60 seconds timeout.
//
//First used @Named("api") and @Named("download").
//
//Then replaced them with custom @ApiClient and @DownloadClient qualifiers.
//
//## Mistake: Missing qualifier
//
//Error:
//[Paste actual build error here]
//
//## Why custom qualifiers are better
//
//1. They are type-safe and reduce mistakes caused by misspelled string names.
//2. They are easier to read and maintain because each qualifier has a meaningful name.
//
//## Conclusion
//
//Qualifiers help Hilt distinguish between multiple objects of the same type.