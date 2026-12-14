package com.example.zd7_v8.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.LiveData
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.zd7_v8.R
import com.example.zd7_v8.Role
import com.example.zd7_v8.SessionManager
import com.example.zd7_v8.data.AppDatabase
import com.example.zd7_v8.data.OrderEntity

class OrdersFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_orders, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val tvEmpty: TextView = view.findViewById(R.id.tvEmpty)
        val recyclerView: RecyclerView = view.findViewById(R.id.rvOrders)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        val adapter = OrderAdapter()
        recyclerView.adapter = adapter

        val db = AppDatabase.get(requireContext())
        val session = SessionManager(requireContext())

        val orders: LiveData<List<OrderEntity>> =
            if (session.role() == Role.CLIENT) db.dao().ordersForClient(session.email())
            else db.dao().orders()

        orders.observe(viewLifecycleOwner) { list ->
            adapter.setItems(list)
            tvEmpty.visibility = if (list.isEmpty()) View.VISIBLE else View.GONE
        }
    }
}
