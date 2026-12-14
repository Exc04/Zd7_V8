package com.example.zd7_v8

import android.content.Context
import android.content.SharedPreferences
import org.json.JSONArray
import org.json.JSONObject

/**
 * Авторизация и хранение сессии в SharedPreferences.
 */
class SessionManager(context: Context) {

    private val prefs: SharedPreferences =
        context.applicationContext.getSharedPreferences(PREFS, Context.MODE_PRIVATE)

    init {
        createDemoUsers()
    }

    private fun createDemoUsers() {
        if (prefs.contains(KEY_USERS)) return
        try {
            val users = JSONArray()
            users.put(user("1", "1@mebel.ru", "12345", Role.WORKER))
            users.put(user("2", "2@mebel.ru", "12345", Role.CLIENT))
            users.put(user("3", "3@mebel.ru", "12345", Role.SUPPLIER))
            prefs.edit().putString(KEY_USERS, users.toString()).apply()
        } catch (ignored: Exception) {
        }
    }

    private fun user(login: String, email: String, password: String, role: String): JSONObject {
        val json = JSONObject()
        json.put("login", login)
        json.put("email", email)
        json.put("password", password)
        json.put("role", role)
        return json
    }

    fun register(login: String, email: String, password: String, role: String): Boolean {
        return try {
            val users = JSONArray(prefs.getString(KEY_USERS, "[]"))
            for (i in 0 until users.length()) {
                if (login == users.getJSONObject(i).optString("login")) return false
            }
            users.put(user(login, email, password, role))
            prefs.edit().putString(KEY_USERS, users.toString()).apply()
            true
        } catch (e: Exception) {
            false
        }
    }

    /**
     * @return true, если логин, пароль и выбранная роль совпали.
     */
    fun login(login: String, password: String, role: String): Boolean {
        try {
            val users = JSONArray(prefs.getString(KEY_USERS, "[]"))
            for (i in 0 until users.length()) {
                val user = users.getJSONObject(i)
                if (login == user.optString("login") &&
                    password == user.optString("password") &&
                    role == user.optString("role")
                ) {
                    prefs.edit()
                        .putBoolean(KEY_LOGGED, true)
                        .putString(KEY_LOGIN, login)
                        .putString(KEY_EMAIL, user.optString("email"))
                        .putString(KEY_ROLE, role)
                        .apply()
                    return true
                }
            }
        } catch (ignored: Exception) {
        }
        return false
    }

    fun isLoggedIn(): Boolean = prefs.getBoolean(KEY_LOGGED, false)

    fun login(): String = prefs.getString(KEY_LOGIN, "") ?: ""

    fun email(): String = prefs.getString(KEY_EMAIL, "") ?: ""

    fun role(): String = prefs.getString(KEY_ROLE, Role.WORKER) ?: Role.WORKER

    fun isWorker(): Boolean = Role.WORKER == role()

    fun logout() {
        prefs.edit()
            .putBoolean(KEY_LOGGED, false)
            .remove(KEY_LOGIN)
            .remove(KEY_EMAIL)
            .remove(KEY_ROLE)
            .apply()
    }

    private companion object {
        const val PREFS = "mebel_prefs2"
        const val KEY_USERS = "users"
        const val KEY_LOGGED = "logged_in"
        const val KEY_LOGIN = "login"
        const val KEY_EMAIL = "email"
        const val KEY_ROLE = "role"
    }
}
