package com.driveradvisor.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.driveradvisor.R
import com.driveradvisor.data.entities.TripEntity
import java.text.SimpleDateFormat
import java.util.*

class TripHistoryAdapter : ListAdapter<TripEntity, TripHistoryAdapter.TripViewHolder>(DiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TripViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_trip, parent, false)
        return TripViewHolder(view)
    }

    override fun onBindViewHolder(holder: TripViewHolder, position: Int) {
        val trip = getItem(position)
        holder.bind(trip)
    }

    class TripViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val dateText: TextView = itemView.findViewById(R.id.trip_date)
        private val priceText: TextView = itemView.findViewById(R.id.trip_price)
        private val distanceText: TextView = itemView.findViewById(R.id.trip_distance)
        private val durationText: TextView = itemView.findViewById(R.id.trip_duration)
        private val netEarningsText: TextView = itemView.findViewById(R.id.trip_net_earnings)
        private val recommendationText: TextView = itemView.findViewById(R.id.trip_recommendation)

        fun bind(trip: TripEntity) {
            val sdf = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
            val date = Date(trip.timestamp)
            dateText.text = sdf.format(date)
            priceText.text = "Precio: ${trip.price} DOP"
            distanceText.text = "Distancia: ${trip.distanceKm} km"
            durationText.text = "Duración: ${trip.durationMin} min"
            netEarningsText.text = "Ganancia neta: ${trip.netEarnings} DOP"
            recommendationText.text = "Recomendación: ${trip.recommendation}"
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<TripEntity>() {
        override fun areItemsTheSame(oldItem: TripEntity, newItem: TripEntity): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: TripEntity, newItem: TripEntity): Boolean {
            return oldItem == newItem
        }
    }
}
