class Logger @Inject constructor() {
    fun log(message: String) {
        Log.d("BootReceiver", message)
    }
}

@AndroidEntryPoint
class BootReceiver : BroadcastReceiver() {

    @Inject
    lateinit var logger: Logger

    override fun onReceive(context: Context, intent: Intent) {
        super.onReceive(context, intent)

        logger.log("Boot completed!")
    }
}

//Hilt injects the Logger when the receiver is created for onReceive.
//
//The receiver is created by the Android system, not directly by our application, so Hilt uses generated receiver code to perform injection before our onReceive method runs.
//
//Calling super.onReceive is not what performs Hilt injection. Removing it should not cause the Logger injection to fail.