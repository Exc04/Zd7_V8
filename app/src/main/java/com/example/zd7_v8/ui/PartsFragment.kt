package com.example.zd7_v8.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.zd7_v8.R
import com.example.zd7_v8.data.AppDatabase

class PartsFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_parts, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val tvEmpty: TextView = view.findViewById(R.id.tvEmpty)
        val recyclerView: RecyclerView = view.findViewById(R.id.rvParts)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        val adapter = PartAdapter()
        recyclerView.adapter = adapter

        AppDatabase.get(requireContext()).dao().partRows()
            .observe(viewLifecycleOwner) { rows ->
                adapter.setItems(rows)
                tvEmpty.visibility = if (rows.isEmpty()) View.VISIBLE else View.GONE
            }
    }
}
