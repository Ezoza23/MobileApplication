class AppContainer(context: Context) {

    private val appContext = context.applicationContext

    val okHttpClient: OkHttpClient by lazy {
        println("created OkHttpClient")
        OkHttpClient.Builder().build()
    }

    val retrofit: Retrofit by lazy {
        println("created Retrofit")

        Retrofit.Builder()
            .baseUrl("https://jsonplaceholder.typicode.com/")
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    val api: ApiService by lazy {
        println("created ApiService")
        retrofit.create(ApiService::class.java)
    }

    val database: AppDatabase by lazy {
        println("created AppDatabase")

        Room.databaseBuilder(
            appContext,
            AppDatabase::class.java,
            "app_database"
        ).build()
    }

    val dao: NoteDao by lazy {
        println("created NoteDao")
        database.noteDao()
    }

    val repository: NoteRepository by lazy {
        println("created NoteRepository")
        NoteRepository(dao, api)
    }
}

class MyApplication : Application() {

    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
    }
}

interface ApiService {
}

@Dao
interface NoteDao {

    @Query("SELECT * FROM notes")
    suspend fun getAllNotes(): List<NoteEntity>

    @Insert
    suspend fun insertNote(note: NoteEntity)
}

@Entity(tableName = "notes")
data class NoteEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val title: String
)

@Database(
    entities = [NoteEntity::class],
    version = 1
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun noteDao(): NoteDao
}

class NoteRepository(
    private val dao: NoteDao,
    private val api: ApiService
) {

    init {
        println("created NoteRepository")
    }
}

val app = application as MyApplication

val repository = app.container.repository
val container = (application as MyApplication).container

val repository = container.repository


class NoteViewModel(
    private val repository: NoteRepository
) : ViewModel()