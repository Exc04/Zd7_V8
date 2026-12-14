package com.example.zd7_v8.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.zd7_v8.Format
import com.example.zd7_v8.R
import com.example.zd7_v8.data.OrderEntity

class OrderAdapter : RecyclerView.Adapter<OrderAdapter.Holder>() {

    private val items = ArrayList<OrderEntity>()

    fun setItems(orders: List<OrderEntity>?) {
        items.clear()
        if (orders != null) items.addAll(orders)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Holder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_order, parent, false)
        return Holder(view)
    }

    override fun onBindViewHolder(holder: Holder, position: Int) {
        val order = items[position]
        holder.number.text = "Заказ № " + order.id
        holder.status.text = order.status
        holder.furniture.text = order.furnitureName + " · " + order.quantity + " шт."
        holder.client.text = "Клиент: " + order.clientName
        holder.date.text = order.date + " · скидка " + order.discount + "%"
        holder.total.text = Format.money(order.total)
    }

    override fun getItemCount(): Int = items.size

    class Holder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val number: TextView = itemView.findViewById(R.id.tvOrderNumber)
        val status: TextView = itemView.findViewById(R.id.tvOrderStatus)
        val furniture: TextView = itemView.findViewById(R.id.tvOrderFurniture)
        val client: TextView = itemView.findViewById(R.id.tvOrderClient)
        val date: TextView = itemView.findViewById(R.id.tvOrderDate)
        val total: TextView = itemView.findViewById(R.id.tvOrderTotal)
    }
}
