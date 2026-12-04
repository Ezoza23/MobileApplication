interface Logger {
    fun log(message: String)
}
import android.util.Log
import javax.inject.Inject

class LogcatLogger @Inject constructor() : Logger {

    override fun log(message: String) {
        Log.d("MyLogger", message)
    }
}
import javax.inject.Inject

class FileLogger @Inject constructor() : Logger {

    override fun log(message: String) {
        println("File: $message")
    }
}
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class LoggingModule {

    @Binds
    abstract fun bindLogger(
        impl: LogcatLogger
    ): Logger
}

//# Hilt @Binds
//
//Created Logger interface with LogcatLogger and FileLogger implementations.
//
//Used @Binds in LoggingModule to tell Hilt which implementation to provide.
//
//Initially used LogcatLogger. Then changed the binding to FileLogger.
//
//All consumers continued working without any changes because they depend on the Logger interface, not a specific implementation.
//
//## Conclusion
//@Binds connects an interface to its implementation and makes switching implementations easy.