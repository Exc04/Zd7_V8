package com.example.zd7_v8.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.zd7_v8.R
import com.example.zd7_v8.data.Supplier
import com.example.zd7_v8.data.SupplierWithCount

class SupplierAdapter(
    private val listener: (Supplier) -> Unit
) : RecyclerView.Adapter<SupplierAdapter.Holder>() {

    private val items = ArrayList<SupplierWithCount>()

    fun setItems(suppliers: List<SupplierWithCount>?) {
        items.clear()
        if (suppliers != null) items.addAll(suppliers)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Holder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_supplier, parent, false)
        return Holder(view)
    }

    override fun onBindViewHolder(holder: Holder, position: Int) {
        val row = items[position]
        val supplier = row.supplier
        holder.name.text = supplier.name
        holder.contact.text = supplier.contact + " · " + supplier.phone
        holder.address.text = supplier.address
        holder.parts.text = "Деталей: " + row.partsCount
        holder.itemView.setOnClickListener { listener(supplier) }
    }

    override fun getItemCount(): Int = items.size

    class Holder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val name: TextView = itemView.findViewById(R.id.tvSupplierName)
        val contact: TextView = itemView.findViewById(R.id.tvSupplierContact)
        val address: TextView = itemView.findViewById(R.id.tvSupplierAddress)
        val parts: TextView = itemView.findViewById(R.id.tvSupplierParts)
    }
}
