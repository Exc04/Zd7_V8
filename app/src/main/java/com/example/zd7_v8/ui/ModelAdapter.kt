package com.example.zd7_v8.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.zd7_v8.Format
import com.example.zd7_v8.R
import com.example.zd7_v8.data.FurnitureItem

class ModelAdapter : RecyclerView.Adapter<ModelAdapter.Holder>() {

    private val items = ArrayList<FurnitureItem>()

    fun setItems(models: List<FurnitureItem>?) {
        items.clear()
        if (models != null) items.addAll(models)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Holder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_furniture_model, parent, false)
        return Holder(view)
    }

    override fun onBindViewHolder(holder: Holder, position: Int) {
        val item = items[position]
        holder.name.text = item.model
        holder.price.text = Format.money(item.price)
    }

    override fun getItemCount(): Int = items.size

    class Holder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val name: TextView = itemView.findViewById(R.id.tvModelName)
        val price: TextView = itemView.findViewById(R.id.tvModelPrice)
    }
}
