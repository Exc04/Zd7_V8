package com.example.zd7_v8.ui

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.zd7_v8.R
import com.example.zd7_v8.SessionManager
import com.example.zd7_v8.data.AppDatabase
import com.google.android.material.floatingactionbutton.FloatingActionButton

class SuppliersFragment : Fragment() {

    private lateinit var db: AppDatabase
    private lateinit var adapter: SupplierAdapter
    private lateinit var tvEmpty: TextView

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_suppliers, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        db = AppDatabase.get(requireContext())
        val session = SessionManager(requireContext())

        tvEmpty = view.findViewById(R.id.tvEmpty)
        val recyclerView: RecyclerView = view.findViewById(R.id.rvSuppliers)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        adapter = SupplierAdapter { supplier ->
            val intent = Intent(requireContext(), SupplierEditActivity::class.java)
            intent.putExtra(SupplierEditActivity.EXTRA_ID, supplier.id)
            startActivity(intent)
        }
        recyclerView.adapter = adapter

        val fab: FloatingActionButton = view.findViewById(R.id.fabAdd)
        fab.visibility = if (session.isWorker()) View.VISIBLE else View.GONE
        fab.setOnClickListener {
            val intent = Intent(requireContext(), SupplierEditActivity::class.java)
            intent.putExtra(SupplierEditActivity.EXTRA_ID, 0)
            startActivity(intent)
        }

        db.dao().suppliersWithCounts().observe(viewLifecycleOwner) { list ->
            adapter.setItems(list)
            tvEmpty.visibility = if (list.isEmpty()) View.VISIBLE else View.GONE
        }
    }
}
