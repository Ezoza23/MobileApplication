@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun database(
        @ApplicationContext context: Context
    ): AppDatabase {
        println("Created AppDatabase")

        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "notes_database"
        ).build()
    }

    @Provides
    fun noteDao(db: AppDatabase): NoteDao {
        println("Created NoteDao")
        return db.noteDao()
    }
}

//# Hilt DatabaseModule
//
//Created DatabaseModule with:
//- @Provides @Singleton for AppDatabase.
//- @Provides for NoteDao.
//- @ApplicationContext to provide the application context.
//
//## Mistake: Removed @ApplicationContext
//
//Error:
//[Paste actual build error here]
//
//## Explanation
//
//A plain Context is ambiguous because Android has different context types, such as Activity Context and Application Context. @ApplicationContext tells Hilt to provide the application context specifically.
//
//## Conclusion
//
//@ApplicationContext helps Hilt choose the correct Context for creating the Room database.