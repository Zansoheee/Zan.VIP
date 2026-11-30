package com.zanstore.vippanel

import android.content.Context

class ServerSelectionManager(context: Context) {
    private val prefs = context.getSharedPreferences("vippanel_server_prefs", Context.MODE_PRIVATE)

    fun saveSelectedServer(server: ServerItem) {
        prefs.edit()
            .putString(KEY_SERVER_ID, server.id)
            .putString(KEY_COUNTRY, server.country)
            .apply()
    }

    fun getSelectedServer(): ServerItem {
        val savedId = prefs.getString(KEY_SERVER_ID, "id-1")
        return ServerRepository.servers.find { it.id == savedId } ?: ServerRepository.servers.first()
    }

    fun formatLabel(server: ServerItem): String {
        val pingText = server.pingMs?.let { " • ${it}ms" } ?: ""
        return "${server.flag} ${server.serverName} (${server.protocol})$pingText"
    }

    companion object {
        private const val KEY_SERVER_ID = "selected_server_id"
        private const val KEY_COUNTRY = "selected_country"
    }
}
