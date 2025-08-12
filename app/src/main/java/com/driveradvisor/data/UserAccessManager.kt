package com.driveradvisor.data

import android.content.Context
import android.content.SharedPreferences
import java.util.*

class UserAccessManager(context: Context) {

    private val prefs: SharedPreferences = context.getSharedPreferences("user_access_prefs", Context.MODE_PRIVATE)

    companion object {
        private const val ACCESS_EXPIRATION_KEY = "access_expiration"
    }

    fun grantAccess(durationMillis: Long) {
        val expirationTime = System.currentTimeMillis() + durationMillis
        prefs.edit().putLong(ACCESS_EXPIRATION_KEY, expirationTime).apply()
    }

    fun revokeAccess() {
        prefs.edit().remove(ACCESS_EXPIRATION_KEY).apply()
    }

    fun hasAccess(): Boolean {
        val expirationTime = prefs.getLong(ACCESS_EXPIRATION_KEY, 0L)
        return System.currentTimeMillis() <= expirationTime
    }

    fun getAccessExpirationDate(): Date? {
        val expirationTime = prefs.getLong(ACCESS_EXPIRATION_KEY, 0L)
        return if (expirationTime > 0) Date(expirationTime) else null
    }
}
