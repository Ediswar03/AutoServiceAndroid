package com.example.autoserviceandroid

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView

class HistoryAdapter(private var items: List<HistoryItem>, private val onItemClick: (HistoryItem) -> Unit) :
    RecyclerView.Adapter<HistoryAdapter.HistoryViewHolder>() {

    class HistoryViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvId: TextView = view.findViewById(R.id.tvId)
        val tvStatus: TextView = view.findViewById(R.id.tvStatus)
        val tvService: TextView = view.findViewById(R.id.tvService)
        val tvBengkel: TextView = view.findViewById(R.id.tvBengkel)
        val tvDate: TextView = view.findViewById(R.id.tvDate)
        val tvPrice: TextView = view.findViewById(R.id.tvPrice)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HistoryViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_history, parent, false)
        return HistoryViewHolder(view)
    }

    override fun onBindViewHolder(holder: HistoryViewHolder, position: Int) {
        val item = items[position]
        holder.tvId.text = item.id
        holder.tvService.text = item.serviceName
        holder.tvBengkel.text = item.workshopName
        holder.tvDate.text = item.date
        holder.tvPrice.text = item.price
        
        holder.tvStatus.text = item.status
        if (item.status == "Selesai") {
            holder.tvStatus.setBackgroundResource(R.drawable.bg_badge_success)
            holder.tvStatus.setTextColor(ContextCompat.getColor(holder.itemView.context, R.color.status_success_text))
        } else if (item.status == "Dibatalkan") {
            holder.tvStatus.setBackgroundResource(R.drawable.bg_badge_danger)
            holder.tvStatus.setTextColor(ContextCompat.getColor(holder.itemView.context, R.color.status_danger_text))
        } else {
            holder.tvStatus.setBackgroundResource(R.drawable.bg_badge_pending)
            holder.tvStatus.setTextColor(ContextCompat.getColor(holder.itemView.context, R.color.text_dark))
        }

        holder.itemView.setOnClickListener {
            onItemClick(item)
        }
    }

    override fun getItemCount(): Int = items.size

    fun updateData(newItems: List<HistoryItem>) {
        items = newItems
        notifyDataSetChanged()
    }
}


