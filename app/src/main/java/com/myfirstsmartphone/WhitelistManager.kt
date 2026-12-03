import android.content.Context

class WhitelistManager(context: Context) {
    private val sp = context.getSharedPreferences("parental_control", Context.MODE_PRIVATE)

    fun saveWhitelist(packageNames: Set<String>) {
        sp.edit().putStringSet("whitelist", packageNames).apply()
    }

    fun getWhitelist(): Set<String> {
        return sp.getStringSet("whitelist", emptySet()) ?: emptySet()
    }

    fun isAllowed(packageName: String): Boolean {
        return getWhitelist().contains(packageName)
    }
}