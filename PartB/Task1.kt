class PermissionModel {

    var granted = false
    var rationale = false
    var dialogShows = true

    private var denials = 0

    fun request(userAllows: Boolean) {

        if (denials >= 2) {
            dialogShows = false
            granted = false
            rationale = false

            println("no dialog, denied immediately")
            return
        }

        dialogShows = true
        granted = userAllows

        if (userAllows) {
            rationale = false
        } else {
            denials++
            rationale = (denials == 1)
        }
    }
}

fun main() {

    val permission = PermissionModel()
    permission.request(false)
    println("Granted: ${permission.granted}, Rationale: ${permission.rationale}, DialogShows: ${permission.dialogShows}")
    permission.request(false)
    println("Granted: ${permission.granted}, Rationale: ${permission.rationale}, DialogShows: ${permission.dialogShows}")
    permission.request(false)
    println("Granted: ${permission.granted}, Rationale: ${permission.rationale}, DialogShows: ${permission.dialogShows}")
    permission.request(true)
    println("Granted: ${permission.granted}, Rationale: ${permission.rationale}, DialogShows: ${permission.dialogShows}")
}
