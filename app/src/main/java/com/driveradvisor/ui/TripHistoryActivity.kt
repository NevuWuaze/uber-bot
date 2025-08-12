package com.driveradvisor.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.driveradvisor.R
import com.driveradvisor.data.TripHistoryDatabase
import com.driveradvisor.data.entities.TripEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import java.io.File
import java.io.FileWriter
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class TripHistoryActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: TripHistoryAdapter
    private lateinit var dailySummaryText: TextView
    private lateinit var weeklySummaryText: TextView
    private lateinit var exportCsvButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_trip_history)

        dailySummaryText = findViewById(R.id.daily_summary_text)
        weeklySummaryText = findViewById(R.id.weekly_summary_text)
        exportCsvButton = findViewById(R.id.export_csv_button)

        recyclerView = findViewById(R.id.trip_history_recycler_view)
        recyclerView.layoutManager = LinearLayoutManager(this)
        adapter = TripHistoryAdapter()
        recyclerView.adapter = adapter

        loadTripHistory()

        exportCsvButton.setOnClickListener {
            exportCsv()
        }
    }

    private fun loadTripHistory() {
        lifecycleScope.launch {
            val trips = withContext(Dispatchers.IO) {
                TripHistoryDatabase.getDatabase(applicationContext).tripDao().getAllTrips()
            }
            adapter.submitList(trips)
            updateSummaries(trips)
        }
    }

    private fun updateSummaries(trips: List<TripEntity>) {
        val calendar = Calendar.getInstance()
        val today = calendar.timeInMillis
        calendar.add(Calendar.DAY_OF_YEAR, -7)
        val weekAgo = calendar.timeInMillis

        val dailyTrips = trips.filter { isSameDay(it.timestamp, today) }
        val weeklyTrips = trips.filter { it.timestamp >= weekAgo }

        val dailySummary = calculateSummary(dailyTrips)
        val weeklySummary = calculateSummary(weeklyTrips)

        dailySummaryText.text = "Resumen diario: ${dailySummary}"
        weeklySummaryText.text = "Resumen semanal: ${weeklySummary}"
    }

    private fun isSameDay(timestamp1: Long, timestamp2: Long): Boolean {
        val sdf = SimpleDateFormat("yyyyMMdd", Locale.getDefault())
        return sdf.format(timestamp1) == sdf.format(timestamp2)
    }

    private fun calculateSummary(trips: List<TripEntity>): String {
        if (trips.isEmpty()) return "No hay datos"

        val totalDistance = trips.sumOf { it.distanceKm }
        val totalDuration = trips.sumOf { it.durationMin }
        val totalNetEarnings = trips.sumOf { it.netEarnings }

        val avgEarningsPerHour = if (totalDuration > 0) totalNetEarnings / (totalDuration / 60.0) else 0.0
        val avgEarningsPerKm = if (totalDistance > 0) totalNetEarnings / totalDistance else 0.0

        return "Km: %.2f, Min: %.0f, Ganancia neta: %.2f, Ganancia/hora: %.2f, Ganancia/km: %.2f".format(
            totalDistance, totalDuration, totalNetEarnings, avgEarningsPerHour, avgEarningsPerKm
        )
    }

    private fun exportCsv() {
        lifecycleScope.launch {
            val trips = withContext(Dispatchers.IO) {
                TripHistoryDatabase.getDatabase(applicationContext).tripDao().getAllTrips()
            }
            val csvFile = File(getExternalFilesDir(null), "trip_history.csv")
            withContext(Dispatchers.IO) {
                FileWriter(csvFile).use { writer ->
                    writer.append("Fecha,Precio,Distancia,Duración,Ganancia neta,Recomendación\n")
                    val sdf = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
                    for (trip in trips) {
                        val date = sdf.format(trip.timestamp)
                        writer.append("$date,${trip.price},${trip.distanceKm},${trip.durationMin},${trip.netEarnings},${trip.recommendation}\n")
                    }
                }
            }
            withContext(Dispatchers.Main) {
                Toast.makeText(this@TripHistoryActivity, "CSV exportado a: ${csvFile.absolutePath}", Toast.LENGTH_LONG).show()
            }
        }
    }
}
