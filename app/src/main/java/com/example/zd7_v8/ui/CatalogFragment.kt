package com.example.zd7_v8.ui

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.constraintlayout.helper.widget.Carousel
import androidx.constraintlayout.motion.widget.MotionLayout
import androidx.fragment.app.Fragment
import androidx.lifecycle.LiveData
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.zd7_v8.Format
import com.example.zd7_v8.R
import com.example.zd7_v8.SessionManager
import com.example.zd7_v8.data.AppDatabase
import com.example.zd7_v8.data.FurnitureType
import com.example.zd7_v8.data.SupplierWithCount
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.android.material.textfield.TextInputEditText

class CatalogFragment : Fragment() {

    private val types = ArrayList<FurnitureType>()

    private lateinit var db: AppDatabase
    private lateinit var session: SessionManager
    private lateinit var carousel: Carousel
    private lateinit var carouselAdapter: Carousel.Adapter
    private lateinit var motionLayout: MotionLayout
    private lateinit var tvName: TextView
    private lateinit var tvInfo: TextView
    private lateinit var tvPrice: TextView
    private lateinit var tvNoSuppliers: TextView
    private var selectedIndex = 0

    private lateinit var supplierAdapter: SupplierAdapter
    private var suppliersLive: LiveData<List<SupplierWithCount>>? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_catalog, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        db = AppDatabase.get(requireContext())
        session = SessionManager(requireContext())

        motionLayout = view.findViewById(R.id.motionLayout)
        carousel = view.findViewById(R.id.carousel)
        tvName = view.findViewById(R.id.tvSelectedName)
        tvInfo = view.findViewById(R.id.tvSelectedInfo)
        tvPrice = view.findViewById(R.id.tvSelectedPrice)
        tvNoSuppliers = view.findViewById(R.id.tvNoSuppliers)
        val cardSelected: View = view.findViewById(R.id.cardSelected)

        setupCarousel()
        setupSupplierSearch(view)

        val fab: FloatingActionButton = view.findViewById(R.id.fabAddType)
        fab.visibility = if (session.isWorker()) View.VISIBLE else View.GONE
        fab.setOnClickListener {
            val intent = Intent(requireContext(), TypeEditActivity::class.java)
            intent.putExtra(TypeEditActivity.EXTRA_ID, 0)
            startActivity(intent)
        }

        cardSelected.setOnClickListener { openSelectedType() }
    }

    private fun setupCarousel() {
        carouselAdapter = object : Carousel.Adapter {
            override fun count(): Int = types.size

            override fun populate(view: View, index: Int) {
                if (index < 0 || index >= types.size) return
                val type = types[index]
                view.setTag(R.id.tag_index, index)
                ImageLoader.load(view as ImageView, type.imageUrl)
            }

            override fun onNewItem(index: Int) {
                if (index >= 0 && index < types.size) {
                    selectedIndex = index
                    showSelected(index)
                }
            }
        }
        carousel.setAdapter(carouselAdapter)

        val imageIds = intArrayOf(
            R.id.image0, R.id.image1, R.id.image2, R.id.image3, R.id.image4
        )
        for (id in imageIds) {
            val image = motionLayout.findViewById<View>(id)
            image.setOnClickListener { clicked ->
                val tag = clicked.getTag(R.id.tag_index)
                if (tag is Int && tag >= 0 && tag < types.size) {
                    openType(types[tag].id)
                }
            }
        }

        db.dao().furnitureTypes().observe(viewLifecycleOwner) { list ->
            types.clear()
            types.addAll(list)
            tvNoSuppliers.visibility = View.GONE

            motionLayout.post {
                carousel.setAdapter(carouselAdapter)
                carousel.jumpToIndex(0)
                if (types.isNotEmpty()) {
                    selectedIndex = 0
                    showSelected(0)
                } else {
                    tvName.text = "Каталог пуст"
                    tvInfo.text = "Добавьте тип мебели"
                    tvPrice.text = ""
                }
            }
        }
    }

    private fun showSelected(index: Int) {
        if (index < 0 || index >= types.size) return
        val type = types[index]
        tvName.text = type.name
        val description = type.description
        tvInfo.text = if (description.isEmpty()) type.category
        else type.category + " · " + description
        tvPrice.text = Format.money(type.price)
    }

    private fun openSelectedType() {
        if (selectedIndex >= 0 && selectedIndex < types.size) {
            openType(types[selectedIndex].id)
        }
    }

    private fun openType(id: Int) {
        val intent = Intent(requireContext(), TypeDetailActivity::class.java)
        intent.putExtra(TypeDetailActivity.EXTRA_ID, id)
        startActivity(intent)
    }

    private fun setupSupplierSearch(root: View) {
        val recyclerView: RecyclerView = root.findViewById(R.id.rvSuppliers)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        supplierAdapter = SupplierAdapter { supplier ->
            val intent = Intent(requireContext(), SupplierEditActivity::class.java)
            intent.putExtra(SupplierEditActivity.EXTRA_ID, supplier.id)
            startActivity(intent)
        }
        recyclerView.adapter = supplierAdapter

        val search: TextInputEditText = root.findViewById(R.id.etSupplierSearch)
        search.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {
            }

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
            }

            override fun afterTextChanged(s: Editable?) {
                loadSuppliers(s?.toString()?.trim() ?: "")
            }
        })
        loadSuppliers("")
    }

    private fun loadSuppliers(query: String) {
        if (!isAdded) return
        suppliersLive?.removeObservers(viewLifecycleOwner)
        val live = db.dao().searchSuppliers(query)
        suppliersLive = live
        live.observe(viewLifecycleOwner) { list ->
            supplierAdapter.setItems(list)
            tvNoSuppliers.visibility =
                if (list.isEmpty()) View.VISIBLE else View.GONE
        }
    }
}
