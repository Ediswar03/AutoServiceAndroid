package com.example.autoserviceandroid

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.widget.AppCompatButton
import androidx.recyclerview.widget.RecyclerView

class PromoAdapter(private val promos: List<Promo>) : RecyclerView.Adapter<PromoAdapter.PromoViewHolder>() {

    class PromoViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val clPromoRoot: View = view.findViewById(R.id.clPromoRoot)
        val ivPromoImage: ImageView = view.findViewById(R.id.ivPromoImage)
        val tvPromoTitle: TextView = view.findViewById(R.id.tvPromoTitle)
        val tvPromoDescription: TextView = view.findViewById(R.id.tvPromoDescription)
        val tvPromoLabel: TextView = view.findViewById(R.id.tvPromoLabel)
        val tvPromoValidity: TextView = view.findViewById(R.id.tvPromoValidity)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PromoViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_promo_slider, parent, false)
        return PromoViewHolder(view)
    }

    override fun onBindViewHolder(holder: PromoViewHolder, position: Int) {
        val promo = promos[position]
        holder.ivPromoImage.setImageResource(promo.imageRes)
        holder.tvPromoTitle.text = promo.percentage
        holder.tvPromoDescription.text = promo.description
        holder.tvPromoLabel.text = promo.label
        holder.tvPromoValidity.text = promo.validity

        holder.itemView.setOnClickListener {
            // Action when promo card is clicked
        }
    }

    override fun getItemCount(): Int = promos.size
}


