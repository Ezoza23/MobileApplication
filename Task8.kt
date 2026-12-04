import javax.inject.Inject

class Logger @Inject constructor() {

    fun log(message: String) {
        println(message)
    }
}
//# Hilt Field Injection
//
//## Logger
//Created Logger with an @Inject constructor and injected it into MainActivity using @Inject lateinit var logger.
//
//        ## Mistake 1: Private field
//Error:
//[Paste actual build error]
//
//Hilt cannot inject private fields because it needs access to the field.
//
//## Mistake 2: Missing @AndroidEntryPoint
//Error:
//[Paste actual Logcat error]
//
//Without @AndroidEntryPoint, Hilt does not inject dependencies into MainActivity, so logger remains uninitialized.
//
//## Why field injection?
//
//Android creates classes such as Activities and Fragments, so we cannot normally pass dependencies through their constructors. Therefore, Hilt uses field injection for these classes.
//
//For ordinary classes, constructor injection is preferred because dependencies are clearly declared in the constructor and the class is easier to test.