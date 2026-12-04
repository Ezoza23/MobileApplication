@ActivityScoped
class ActivityHelper @Inject constructor()

@Singleton
class MyManager @Inject constructor(
    private val helper: ActivityHelper
)

//The first error prevents a Singleton from holding an Activity-scoped object after the Activity is destroyed. This could cause an Activity memory leak.
//
//The second error prevents a Singleton from keeping an Activity Context for the application's lifetime. This could also cause an Activity memory leak.

