package com.example.zd7_v8.ui

import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.zd7_v8.Format
import com.example.zd7_v8.R
import com.example.zd7_v8.SessionManager
import com.example.zd7_v8.data.AppDatabase
import com.example.zd7_v8.data.PartRow
import com.example.zd7_v8.data.Supplier
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.button.MaterialButton
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.textfield.TextInputEditText

class SupplierEditActivity : AppCompatActivity() {

    private lateinit var db: AppDatabase
    private var supplierId = 0
    private var current: Supplier? = null
    private var canEdit = false

    private lateinit var etName: TextInputEditText
    private lateinit var etContact: TextInputEditText
    private lateinit var etPhone: TextInputEditText
    private lateinit var etEmail: TextInputEditText
    private lateinit var etAddress: TextInputEditText
    private lateinit var tvParts: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_supplier_edit)

        canEdit = SessionManager(this).isWorker()
        db = AppDatabase.get(this)
        supplierId = intent.getIntExtra(EXTRA_ID, 0)

        val toolbar: MaterialToolbar = findViewById(R.id.toolbar)
        toolbar.setNavigationIcon(androidx.appcompat.R.drawable.abc_ic_ab_back_material)
        toolbar.setNavigationOnClickListener { finish() }
        toolbar.title = if (supplierId > 0) "Поставщик" else "Новый поставщик"

        etName = findViewById(R.id.etName)
        etContact = findViewById(R.id.etContact)
        etPhone = findViewById(R.id.etPhone)
        etEmail = findViewById(R.id.etEmail)
        etAddress = findViewById(R.id.etAddress)
        tvParts = findViewById(R.id.tvParts)

        val btnSave: MaterialButton = findViewById(R.id.btnSave)
        val btnDelete: MaterialButton = findViewById(R.id.btnDelete)
        btnSave.setOnClickListener { save() }
        btnDelete.setOnClickListener { confirmDelete() }

        if (!canEdit) {
            btnSave.visibility = View.GONE
            btnDelete.visibility = View.GONE
            etName.isEnabled = false
            etContact.isEnabled = false
            etPhone.isEnabled = false
            etEmail.isEnabled = false
            etAddress.isEnabled = false
        }

        if (supplierId > 0) {
            load()
            loadParts()
        } else {
            btnDelete.visibility = View.GONE
            tvParts.text = "Детали появятся после сохранения поставщика"
        }
    }

    private fun load() {
        AppDatabase.IO.execute {
            val supplier: Supplier? = db.dao().supplierById(supplierId)
            runOnUiThread {
                if (supplier == null) {
                    finish()
                    return@runOnUiThread
                }
                current = supplier
                etName.setText(supplier.name)
                etContact.setText(supplier.contact)
                etPhone.setText(supplier.phone)
                etEmail.setText(supplier.email)
                etAddress.setText(supplier.address)
            }
        }
    }

    private fun loadParts() {
        db.dao().partsBySupplier(supplierId).observe(this) { rows -> showParts(rows) }
    }

    private fun showParts(rows: List<PartRow>) {
        if (rows.isEmpty()) {
            tvParts.text = "Детали не указаны"
            return
        }
        val builder = StringBuilder()
        for (row in rows) {
            builder.append("• ")
                .append(row.typeName)
                .append(": ")
                .append(row.name)
                .append(" (")
                .append(row.material)
                .append(", ")
                .append(Format.number(row.weight))
                .append(" г, ⌀ ")
                .append(Format.number(row.diameter))
                .append(" мм) — ")
                .append(Format.money(row.price))
                .append("\n")
        }
        tvParts.text = builder.toString().trim()
    }

    private fun save() {
        val name = text(etName)
        if (name.isEmpty()) {
            Toast.makeText(this, "Введите название поставщика", Toast.LENGTH_SHORT).show()
            return
        }
        val contact = text(etContact)
        val phone = text(etPhone)
        val email = text(etEmail)
        val address = text(etAddress)

        AppDatabase.IO.execute {
            val supplier = current
            if (supplier == null) {
                db.dao().insertSupplier(
                    Supplier(
                        name = name,
                        contact = contact,
                        phone = phone,
                        email = email,
                        address = address
                    )
                )
            } else {
                supplier.name = name
                supplier.contact = contact
                supplier.phone = phone
                supplier.email = email
                supplier.address = address
                db.dao().updateSupplier(supplier)
            }
            runOnUiThread {
                Toast.makeText(this, "Сохранено", Toast.LENGTH_SHORT).show()
                finish()
            }
        }
    }

    private fun confirmDelete() {
        MaterialAlertDialogBuilder(this)
            .setTitle("Удалить поставщика?")
            .setPositiveButton("Удалить") { _, _ ->
                AppDatabase.IO.execute {
                    db.dao().deleteSupplier(supplierId)
                    runOnUiThread {
                        Toast.makeText(this, "Удалено", Toast.LENGTH_SHORT).show()
                        finish()
                    }
                }
            }
            .setNegativeButton("Отмена", null)
            .show()
    }

    private fun text(editText: TextInputEditText): String =
        editText.text?.toString()?.trim() ?: ""

    companion object {
        const val EXTRA_ID = "supplier_id"
    }
}
