package com.example.zd7_v8.ui

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.zd7_v8.R
import com.example.zd7_v8.SessionManager
import com.example.zd7_v8.data.AppDatabase
import com.example.zd7_v8.data.FurnitureType
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.button.MaterialButton
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.textfield.TextInputEditText
import java.util.Locale

class TypeEditActivity : AppCompatActivity() {

    private lateinit var db: AppDatabase
    private var typeId = 0
    private var current: FurnitureType? = null

    private lateinit var etName: TextInputEditText
    private lateinit var etCategory: TextInputEditText
    private lateinit var etPrice: TextInputEditText
    private lateinit var etImageUrl: TextInputEditText
    private lateinit var etDescription: TextInputEditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_type_edit)

        if (!SessionManager(this).isWorker()) {
            finish()
            return
        }

        db = AppDatabase.get(this)
        typeId = intent.getIntExtra(EXTRA_ID, 0)

        val toolbar: MaterialToolbar = findViewById(R.id.toolbar)
        toolbar.setNavigationIcon(androidx.appcompat.R.drawable.abc_ic_ab_back_material)
        toolbar.setNavigationOnClickListener { finish() }
        toolbar.title = if (typeId > 0) "Изменить тип мебели" else "Новый тип мебели"

        etName = findViewById(R.id.etName)
        etCategory = findViewById(R.id.etCategory)
        etPrice = findViewById(R.id.etPrice)
        etImageUrl = findViewById(R.id.etImageUrl)
        etDescription = findViewById(R.id.etDescription)

        val btnSave: MaterialButton = findViewById(R.id.btnSave)
        val btnDelete: MaterialButton = findViewById(R.id.btnDelete)
        btnSave.setOnClickListener { save() }
        btnDelete.setOnClickListener { confirmDelete() }

        if (typeId > 0) {
            load()
        } else {
            btnDelete.visibility = View.GONE
        }
    }

    private fun load() {
        AppDatabase.IO.execute {
            val type: FurnitureType? = db.dao().furnitureTypeById(typeId)
            runOnUiThread {
                if (type == null) {
                    finish()
                    return@runOnUiThread
                }
                current = type
                etName.setText(type.name)
                etCategory.setText(type.category)
                etPrice.setText(String.format(Locale.US, "%.2f", type.price))
                etImageUrl.setText(type.imageUrl)
                etDescription.setText(type.description)
            }
        }
    }

    private fun save() {
        val name = text(etName)
        val category = text(etCategory)
        val priceText = text(etPrice)
        val imageUrl = text(etImageUrl)
        val description = text(etDescription)

        if (name.isEmpty()) {
            Toast.makeText(this, "Введите название", Toast.LENGTH_SHORT).show()
            return
        }
        if (category.isEmpty()) {
            Toast.makeText(this, "Введите тип мебели", Toast.LENGTH_SHORT).show()
            return
        }
        val price: Double = try {
            val value = priceText.toDouble()
            if (value < 0) throw NumberFormatException()
            value
        } catch (e: NumberFormatException) {
            Toast.makeText(this, "Введите корректную цену", Toast.LENGTH_SHORT).show()
            return
        }

        AppDatabase.IO.execute {
            val type = current
            if (type == null) {
                db.dao().insertFurnitureType(
                    FurnitureType(
                        name = name,
                        category = category,
                        imageUrl = imageUrl,
                        description = description,
                        price = price
                    )
                )
            } else {
                type.name = name
                type.category = category
                type.price = price
                type.imageUrl = imageUrl
                type.description = description
                db.dao().updateFurnitureType(type)
            }
            runOnUiThread {
                Toast.makeText(this, "Сохранено", Toast.LENGTH_SHORT).show()
                finish()
            }
        }
    }

    private fun confirmDelete() {
        MaterialAlertDialogBuilder(this)
            .setTitle("Удалить тип мебели?")
            .setPositiveButton("Удалить") { _, _ ->
                AppDatabase.IO.execute {
                    db.dao().deleteFurnitureType(typeId)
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
        const val EXTRA_ID = "type_id"
    }
}
