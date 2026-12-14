package com.example.zd7_v8.ui

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.util.Patterns
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.zd7_v8.R
import com.example.zd7_v8.SessionManager
import com.example.zd7_v8.data.AppDatabase
import com.example.zd7_v8.data.Client
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.button.MaterialButton
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.textfield.TextInputEditText
import java.util.Locale

class ClientEditActivity : AppCompatActivity() {

    private lateinit var db: AppDatabase
    private var clientId = 0
    private var current: Client? = null

    private lateinit var etName: TextInputEditText
    private lateinit var etEmail: TextInputEditText
    private lateinit var etPhone: TextInputEditText
    private lateinit var etTotal: TextInputEditText
    private lateinit var tvDiscount: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_client_edit)

        if (!SessionManager(this).isWorker()) {
            finish()
            return
        }

        db = AppDatabase.get(this)
        clientId = intent.getIntExtra(EXTRA_ID, 0)

        val toolbar: MaterialToolbar = findViewById(R.id.toolbar)
        toolbar.setNavigationIcon(androidx.appcompat.R.drawable.abc_ic_ab_back_material)
        toolbar.setNavigationOnClickListener { finish() }
        toolbar.title = if (clientId > 0) "Изменить клиента" else "Новый клиент"

        etName = findViewById(R.id.etName)
        etEmail = findViewById(R.id.etEmail)
        etPhone = findViewById(R.id.etPhone)
        etTotal = findViewById(R.id.etTotal)
        tvDiscount = findViewById(R.id.tvDiscount)

        val btnSave: MaterialButton = findViewById(R.id.btnSave)
        val btnDelete: MaterialButton = findViewById(R.id.btnDelete)
        btnSave.setOnClickListener { save() }
        btnDelete.setOnClickListener { confirmDelete() }

        etTotal.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {
            }

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
            }

            override fun afterTextChanged(s: Editable?) {
                updateDiscount()
            }
        })

        if (clientId > 0) {
            load()
        } else {
            btnDelete.visibility = View.GONE
            updateDiscount()
        }
    }

    private fun load() {
        AppDatabase.IO.execute {
            val client: Client? = db.dao().clientById(clientId)
            runOnUiThread {
                if (client == null) {
                    finish()
                    return@runOnUiThread
                }
                current = client
                etName.setText(client.fullName)
                etEmail.setText(client.email)
                etPhone.setText(client.phone)
                etTotal.setText(String.format(Locale.US, "%.2f", client.totalPurchases))
                updateDiscount()
            }
        }
    }

    private fun updateDiscount() {
        val temp = Client(totalPurchases = parseTotal())
        tvDiscount.text = "Рассчитанная скидка: " + temp.discountPercent() + "%"
    }

    private fun save() {
        val name = text(etName)
        val email = text(etEmail)
        val phone = text(etPhone)
        val total = parseTotal()

        if (name.isEmpty()) {
            Toast.makeText(this, "Введите ФИО клиента", Toast.LENGTH_SHORT).show()
            return
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            Toast.makeText(this, "Введите корректный адрес почты", Toast.LENGTH_SHORT).show()
            return
        }

        AppDatabase.IO.execute {
            val client = current
            if (client == null) {
                db.dao().insertClient(
                    Client(fullName = name, email = email, phone = phone, totalPurchases = total)
                )
            } else {
                client.fullName = name
                client.email = email
                client.phone = phone
                client.totalPurchases = total
                db.dao().updateClient(client)
            }
            runOnUiThread {
                Toast.makeText(this, "Сохранено", Toast.LENGTH_SHORT).show()
                finish()
            }
        }
    }

    private fun confirmDelete() {
        MaterialAlertDialogBuilder(this)
            .setTitle("Удалить клиента?")
            .setPositiveButton("Удалить") { _, _ ->
                AppDatabase.IO.execute {
                    db.dao().deleteClient(clientId)
                    runOnUiThread {
                        Toast.makeText(this, "Удалено", Toast.LENGTH_SHORT).show()
                        finish()
                    }
                }
            }
            .setNegativeButton("Отмена", null)
            .show()
    }

    private fun parseTotal(): Double = text(etTotal).toDoubleOrNull() ?: 0.0

    private fun text(editText: TextInputEditText): String =
        editText.text?.toString()?.trim() ?: ""

    companion object {
        const val EXTRA_ID = "client_id"
    }
}
