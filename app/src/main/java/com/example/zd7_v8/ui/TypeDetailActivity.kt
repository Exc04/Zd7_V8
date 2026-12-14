package com.example.zd7_v8.ui

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.zd7_v8.Format
import com.example.zd7_v8.R
import com.example.zd7_v8.SessionManager
import com.example.zd7_v8.data.AppDatabase
import com.example.zd7_v8.data.FurnitureType
import com.example.zd7_v8.data.Part
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.button.MaterialButton
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class TypeDetailActivity : AppCompatActivity() {

    private lateinit var db: AppDatabase
    private var typeId = 0
    private lateinit var image: ImageView
    private lateinit var tvName: TextView
    private lateinit var tvCategory: TextView
    private lateinit var tvPrice: TextView
    private lateinit var tvDescription: TextView
    private lateinit var tvParts: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_type_detail)

        db = AppDatabase.get(this)
        typeId = intent.getIntExtra(EXTRA_ID, 0)

        val toolbar: MaterialToolbar = findViewById(R.id.toolbar)
        toolbar.setNavigationIcon(androidx.appcompat.R.drawable.abc_ic_ab_back_material)
        toolbar.setNavigationOnClickListener { finish() }

        image = findViewById(R.id.ivImage)
        tvName = findViewById(R.id.tvName)
        tvCategory = findViewById(R.id.tvCategory)
        tvPrice = findViewById(R.id.tvPrice)
        tvDescription = findViewById(R.id.tvDescription)
        tvParts = findViewById(R.id.tvParts)

        val btnEdit: MaterialButton = findViewById(R.id.btnEdit)
        val btnDelete: MaterialButton = findViewById(R.id.btnDelete)
        val session = SessionManager(this)
        if (!session.isWorker()) {
            findViewById<View>(R.id.buttonsPanel).visibility = View.GONE
        }

        btnEdit.setOnClickListener {
            val intent = Intent(this, TypeEditActivity::class.java)
            intent.putExtra(TypeEditActivity.EXTRA_ID, typeId)
            startActivity(intent)
        }
        btnDelete.setOnClickListener { confirmDelete() }

        val recyclerView: RecyclerView = findViewById(R.id.rvModels)
        recyclerView.layoutManager = LinearLayoutManager(this)
        val modelAdapter = ModelAdapter()
        recyclerView.adapter = modelAdapter

        val tvNoModels: TextView = findViewById(R.id.tvNoModels)
        db.dao().furnitureItems(typeId).observe(this) { items ->
            modelAdapter.setItems(items)
            tvNoModels.visibility = if (items.isEmpty()) View.VISIBLE else View.GONE
        }

        db.dao().partsForFurnitureType(typeId).observe(this) { parts -> showParts(parts) }
    }

    override fun onResume() {
        super.onResume()
        loadType()
    }

    private fun loadType() {
        if (typeId <= 0) {
            finish()
            return
        }
        AppDatabase.IO.execute {
            val type: FurnitureType? = db.dao().furnitureTypeById(typeId)
            runOnUiThread {
                if (type == null) {
                    finish()
                    return@runOnUiThread
                }
                tvName.text = type.name
                tvCategory.text = type.category
                tvPrice.text = Format.money(type.price)
                tvDescription.text = type.description
                ImageLoader.load(image, type.imageUrl)
            }
        }
    }

    private fun showParts(parts: List<Part>) {
        if (parts.isEmpty()) {
            tvParts.text = "Детали не указаны"
            return
        }
        val builder = StringBuilder()
        for (part in parts) {
            builder.append("• ")
                .append(part.name)
                .append(" — ")
                .append(part.material)
                .append(", ")
                .append(Format.number(part.weight))
                .append(" г, ⌀ ")
                .append(Format.number(part.diameter))
                .append(" мм\n")
        }
        tvParts.text = builder.toString().trim()
    }

    private fun confirmDelete() {
        MaterialAlertDialogBuilder(this)
            .setTitle("Удалить тип мебели?")
            .setMessage("Вместе с ним удалятся его модели.")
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

    companion object {
        const val EXTRA_ID = "type_id"
    }
}
