package com.example.zd7_v8

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.MaterialAutoCompleteTextView
import com.google.android.material.textfield.TextInputEditText

class LoginActivity : AppCompatActivity() {

    private lateinit var session: SessionManager
    private lateinit var etEmail: TextInputEditText
    private lateinit var etLogin: TextInputEditText
    private lateinit var etPassword: TextInputEditText
    private lateinit var actRole: MaterialAutoCompleteTextView
    private var selectedRole: String = Role.WORKER

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        session = SessionManager(this)
        if (session.isLoggedIn()) {
            openHome()
            return
        }

        setContentView(R.layout.activity_login)

        etEmail = findViewById(R.id.etEmail)
        etLogin = findViewById(R.id.etLogin)
        etPassword = findViewById(R.id.etPassword)
        actRole = findViewById(R.id.actRole)

        val roles = Role.titles()
        val roleAdapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, roles)
        actRole.setAdapter(roleAdapter)
        actRole.setText(roles[0], false)

        actRole.setOnItemClickListener { _, _, position, _ ->
            selectedRole = Role.valueAt(position)
        }

        val btnLogin: MaterialButton = findViewById(R.id.btnLogin)
        val btnRegister: MaterialButton = findViewById(R.id.btnRegister)

        btnLogin.setOnClickListener { doLogin() }
        btnRegister.setOnClickListener { doRegister() }
    }

    private fun doLogin() {
        val email = text(etEmail)
        val login = text(etLogin)
        val password = text(etPassword)

        if (!validate(email, login, password)) return

        if (session.login(login, password, selectedRole)) {
            openHome()
        } else {
            Toast.makeText(this, "Неверный логин, пароль или режим работы", Toast.LENGTH_SHORT).show()
        }
    }

    private fun doRegister() {
        val email = text(etEmail)
        val login = text(etLogin)
        val password = text(etPassword)

        if (!validate(email, login, password)) return

        if (session.register(login, email, password, selectedRole)) {
            session.login(login, password, selectedRole)
            openHome()
        } else {
            Toast.makeText(this, "Логин уже занят", Toast.LENGTH_SHORT).show()
        }
    }

    /**
     * Проверка правильности ввода почты, логина и пароля.
     */
    private fun validate(email: String, login: String, password: String): Boolean {
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            Toast.makeText(this, "Введите корректный адрес почты", Toast.LENGTH_SHORT).show()
            return false
        }
        if (!login.matches(Regex("[A-Za-z0-9_]{1,20}"))) {
            Toast.makeText(this, "Логин: до 20 символов, буквы, цифры или _", Toast.LENGTH_SHORT).show()
            return false
        }
        if (password.length < 5) {
            Toast.makeText(this, "Пароль должен содержать не менее 5 символов", Toast.LENGTH_SHORT).show()
            return false
        }
        return true
    }

    private fun text(editText: TextInputEditText): String =
        editText.text?.toString()?.trim() ?: ""

    private fun openHome() {
        val intent = Intent(this, HomeActivity::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
        startActivity(intent)
        finish()
    }
}
