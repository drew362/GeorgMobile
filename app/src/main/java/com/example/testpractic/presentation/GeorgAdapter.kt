package com.example.testpractic.presentation

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.testpractic.domain.Georg
import com.example.testpractic.R

class GeorgAdapter : RecyclerView.Adapter<GeorgAdapter.GeorgViewHolder>() {

    private var items: List<Georg> = emptyList()

    // Обновление данных в адаптере
    fun submitList(newList: List<Georg>) {
        items = newList
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): GeorgViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_georg, parent, false)
        return GeorgViewHolder(view)
    }

    override fun onBindViewHolder(holder: GeorgViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size

    class GeorgViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvFio: TextView = itemView.findViewById(R.id.tvFio)
        private val tvNumber: TextView = itemView.findViewById(R.id.tvNumber)
        private val tvDescription: TextView = itemView.findViewById(R.id.tvDescription)

        fun bind(georg: Georg) {
            tvFio.text = georg.fio
            tvNumber.text = "Номер: ${georg.number}"
            tvDescription.text = georg.description
        }
    }
}
