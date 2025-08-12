package com.driveradvisor.ui

import android.content.Context
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.driveradvisor.R

class SettingsActivity : AppCompatActivity() {

    private lateinit var fuelConsumptionInput: EditText
    private lateinit var fuelPriceInput: EditText
    private lateinit var costPerKmInput: EditText
    private lateinit var tollsInput: EditText
    private lateinit var maintenanceInput: EditText
    private lateinit var uberCommissionInput: EditText
    private lateinit var saveButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        fuelConsumptionInput = findViewById(R.id.input_fuel_consumption)
        fuelPriceInput = findViewById(R.id.input_fuel_price)
        costPerKmInput = findViewById(R.id.input_cost_per_km)
        tollsInput = findViewById(R.id.input_tolls)
        maintenanceInput = findViewById(R.id.input_maintenance)
        uberCommissionInput = findViewById(R.id.input_uber_commission)
        saveButton = findViewById(R.id.button_save)

        loadSettings()

        saveButton.setOnClickListener {
            saveSettings()
        }
    }

    private fun loadSettings() {
        val prefs = getSharedPreferences("driver_advisor_prefs", Context.MODE_PRIVATE)
        fuelConsumptionInput.setText(prefs.getString("fuel_consumption", "10.0"))
        fuelPriceInput.setText(prefs.getString("fuel_price", "250.0"))
        costPerKmInput.setText(prefs.getString("cost_per_km", "10.0"))
        tollsInput.setText(prefs.getString("tolls", "0.0"))
        maintenanceInput.setText(prefs.getString("maintenance", "0.0"))
        uberCommissionInput.setText(prefs.getString("uber_commission", "25.0"))
    }

    private fun saveSettings() {
        val prefs = getSharedPreferences("driver_advisor_prefs", Context.MODE_PRIVATE)
        with(prefs.edit()) {
            putString("fuel_consumption", fuelConsumptionInput.text.toString())
            putString("fuel_price", fuelPriceInput.text.toString())
            putString("cost_per_km", costPerKmInput.text.toString())
            putString("tolls", tollsInput.text.toString())
            putString("maintenance", maintenanceInput.text.toString())
            putString("uber_commission", uberCommissionInput.text.toString())
            apply()
        }
        Toast.makeText(this, "Configuración guardada", Toast.LENGTH_SHORT).show()
    }
}
