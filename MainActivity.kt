import android.os.Bundle
import androidx.activity.ComponentActivity
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject
    lateinit var logger: Logger

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        logger.log("MainActivity started")
    }
}

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject
    lateinit var firstA: A

    @Inject
    lateinit var secondA: A

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        println("Same object: ${firstA === secondA}")
    }
}

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject
    lateinit var logger: Logger

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        logger.log("Application started")
    }
}

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val viewModel: GitHubViewModel by viewModels()
}

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject lateinit var noScope: NoScope
    @Inject lateinit var singleton: SingletonObject
    @Inject lateinit var retained: RetainedObject

    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        println("MainActivity NoScope: ${noScope.id}")
        println("MainActivity Singleton: ${singleton.id}")
        println("MainActivity Retained: ${retained.id}")

        println("MainActivity ViewModel NoScope: ${viewModel.noScope.id}")
        println("MainActivity ViewModel Singleton: ${viewModel.singleton.id}")
        println("MainActivity ViewModel Retained: ${viewModel.retained.id}")
        println("MainActivity ViewModel Scoped: ${viewModel.viewModelObject.id}")
    }
}