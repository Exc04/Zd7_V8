package com.example.zd7_v8.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.zd7_v8.Format
import com.example.zd7_v8.R
import com.example.zd7_v8.data.PartRow

class PartAdapter : RecyclerView.Adapter<PartAdapter.Holder>() {

    private val items = ArrayList<PartRow>()

    fun setItems(rows: List<PartRow>?) {
        items.clear()
        if (rows != null) items.addAll(rows)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Holder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_part, parent, false)
        return Holder(view)
    }

    override fun onBindViewHolder(holder: Holder, position: Int) {
        val row = items[position]

        val showHeader = position == 0 || row.typeName != items[position - 1].typeName
        holder.type.text = row.typeName
        holder.type.visibility = if (showHeader) View.VISIBLE else View.GONE

        holder.name.text = row.name
        holder.info.text = row.material +
            " · " + Format.number(row.weight) + " г" +
            " · ⌀ " + Format.number(row.diameter) + " мм" +
            " · " + Format.money(row.price)

        val suppliers = row.supplierNames
        holder.suppliers.text = "Поставщики: " +
            if (suppliers.isNullOrEmpty()) "нет данных"
            else suppliers.replace(",", ", ")
    }

    override fun getItemCount(): Int = items.size

    class Holder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val type: TextView = itemView.findViewById(R.id.tvPartType)
        val name: TextView = itemView.findViewById(R.id.tvPartName)
        val info: TextView = itemView.findViewById(R.id.tvPartInfo)
        val suppliers: TextView = itemView.findViewById(R.id.tvPartSuppliers)
    }
}
