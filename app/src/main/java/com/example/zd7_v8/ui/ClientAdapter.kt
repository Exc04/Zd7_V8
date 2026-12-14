package com.example.zd7_v8.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.zd7_v8.Format
import com.example.zd7_v8.R
import com.example.zd7_v8.data.Client

class ClientAdapter(
    private val listener: (Client) -> Unit
) : RecyclerView.Adapter<ClientAdapter.Holder>() {

    private val items = ArrayList<Client>()

    fun setItems(clients: List<Client>?) {
        items.clear()
        if (clients != null) items.addAll(clients)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Holder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_client, parent, false)
        return Holder(view)
    }

    override fun onBindViewHolder(holder: Holder, position: Int) {
        val client = items[position]
        holder.name.text = client.fullName
        holder.contact.text = client.email + " · " + client.phone
        holder.purchases.text = "Покупки: " + Format.money(client.totalPurchases)
        holder.discount.text = "Скидка " + client.discountPercent() + "%"
        holder.itemView.setOnClickListener { listener(client) }
    }

    override fun getItemCount(): Int = items.size

    class Holder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val name: TextView = itemView.findViewById(R.id.tvClientName)
        val contact: TextView = itemView.findViewById(R.id.tvClientContact)
        val purchases: TextView = itemView.findViewById(R.id.tvClientPurchases)
        val discount: TextView = itemView.findViewById(R.id.tvClientDiscount)
    }
}
