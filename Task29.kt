@Module
@TestInstallIn(
    components = [SingletonComponent::class],
    replaces = [DatabaseModule::class]
)
object TestDatabaseModule {

    @Provides
    @Singleton
    fun provideTestDatabase(
        @ApplicationContext context: Context
    ): AppDatabase {
        return Room.inMemoryDatabaseBuilder(
            context,
            AppDatabase::class.java
        )
            .allowMainThreadQueries()
            .build()
    }

    @Provides
    fun provideNoteDao(database: AppDatabase): NoteDao {
        return database.noteDao()
    }
}

@HiltAndroidTest
class NotesScreenTest {

    @get:Rule
    val hiltRule = HiltAndroidRule(this)

    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Before
    fun setup() {
        hiltRule.inject()
    }

    @Test
    fun addNote_displaysNoteOnScreen() {
        composeRule.onNodeWithText("Add note").performClick()

        composeRule.onNodeWithText("Note title")
            .performTextInput("Test note")

        composeRule.onNodeWithText("Save").performClick()

        composeRule.onNodeWithText("Test note")
            .assertIsDisplayed()
    }
}

//TestDatabaseModule replaces DatabaseModule during instrumented tests.
//
//It provides an in-memory Room database instead of the real database.
//
//The test adds a note through the UI and checks that it appears on the screen.
//
//Running the test again starts with an empty database because the in-memory database does not keep data between test application instances.