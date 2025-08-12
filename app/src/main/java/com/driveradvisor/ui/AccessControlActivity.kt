package com.driveradvisor.ui

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.driveradvisor.R
import com.driveradvisor.data.UserAccessManager
import java.util.concurrent.TimeUnit

class AccessControlActivity : AppCompatActivity() {

    private lateinit var accessDurationInput: EditText
    private lateinit var grantAccessButton: Button
    private lateinit var revokeAccessButton: Button
    private lateinit var accessStatusText: TextView

    private lateinit var userAccessManager: UserAccessManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_access_control)

        accessDurationInput = findViewById(R.id.input_access_duration)
        grantAccessButton = findViewById(R.id.button_grant_access)
        revokeAccessButton = findViewById(R.id.button_revoke_access)
        accessStatusText = findViewById(R.id.text_access_status)

        userAccessManager = UserAccessManager(this)

        updateAccessStatus()

        grantAccessButton.setOnClickListener {
            val durationStr = accessDurationInput.text.toString()
            val durationDays = durationStr.toLongOrNull()
            if (durationDays != null && durationDays > 0) {
                val durationMillis = TimeUnit.DAYS.toMillis(durationDays)
                userAccessManager.grantAccess(durationMillis)
                Toast.makeText(this, "Acceso concedido por $durationDays días", Toast.LENGTH_SHORT).show()
                updateAccessStatus()
            } else {
                Toast.makeText(this, "Ingrese un número válido de días", Toast.LENGTH_SHORT).show()
            }
        }

        revokeAccessButton.setOnClickListener {
            userAccessManager.revokeAccess()
            Toast.makeText(this, "Acceso revocado", Toast.LENGTH_SHORT).show()
            updateAccessStatus()
        }
    }

    private fun updateAccessStatus() {
        if (userAccessManager.hasAccess()) {
            val expiration = userAccessManager.getAccessExpirationDate()
            accessStatusText.text = "Acceso activo hasta: $expiration"
        } else {
            accessStatusText.text = "No tiene acceso activo"
        }
    }
}
