package com.driveradvisor.service

import android.util.Log

object NotificationParser {

    fun extractPrice(text: String?): Double {
        if (text == null) return 0.0
        // Example: "$15.50" or "15.50 USD"
        val regex = Regex("""\$?(\d+(\.\d{1,2})?)""")
        val match = regex.find(text)
        return match?.groups?.get(1)?.value?.toDoubleOrNull() ?: 0.0
    }

    fun extractDistance(text: String?): Double {
        if (text == null) return 0.0
        // Example: "10 km" or "10.5 km"
        val regex = Regex("""(\d+(\.\d{1,2})?)\s?km""", RegexOption.IGNORE_CASE)
        val match = regex.find(text)
        return match?.groups?.get(1)?.value?.toDoubleOrNull() ?: 0.0
    }

    fun extractDuration(text: String?): Double {
        if (text == null) return 0.0
        // Example: "30 min" or "1 hr 15 min"
        val minRegex = Regex("""(\d+)\s?min""", RegexOption.IGNORE_CASE)
        val hrRegex = Regex("""(\d+)\s?hr""", RegexOption.IGNORE_CASE)

        val minMatch = minRegex.find(text)
        val hrMatch = hrRegex.find(text)

        val minutes = minMatch?.groups?.get(1)?.value?.toIntOrNull() ?: 0
        val hours = hrMatch?.groups?.get(1)?.value?.toIntOrNull() ?: 0

        return hours * 60 + minutes.toDouble()
    }

    fun extractServiceType(text: String?): String {
        if (text == null) return "uberX"
        // Example: "uberX", "Comfort", "Uber Black"
        val types = listOf("uberX", "Comfort", "Uber Black", "UberXL", "Uber Pool")
        for (type in types) {
            if (text.contains(type, ignoreCase = true)) {
                return type
            }
        }
        return "uberX"
    }
}
