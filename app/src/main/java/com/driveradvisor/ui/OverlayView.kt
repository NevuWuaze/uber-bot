package com.driveradvisor.ui

import android.content.Context
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.WindowManager
import android.widget.LinearLayout
import android.widget.TextView
import com.driveradvisor.utils.TripMetrics

class OverlayView(context: Context) : LinearLayout(context) {

    private val earningsPerHourText: TextView
    private val earningsPerKmText: TextView
    private val netEarningsText: TextView
    private val earningsPercentText: TextView
    private val recommendationText: TextView

    private val windowManager = context.getSystemService(Context.WINDOW_SERVICE) as WindowManager
    private val layoutParams = WindowManager.LayoutParams(
        WindowManager.LayoutParams.WRAP_CONTENT,
        WindowManager.LayoutParams.WRAP_CONTENT,
        WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
        WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN,
        android.graphics.PixelFormat.TRANSLUCENT
    ).apply {
        gravity = Gravity.TOP or Gravity.END
        x = 20
        y = 100
    }

    init {
        orientation = VERTICAL
        val background = GradientDrawable()
        background.setColor(Color.TRANSPARENT) // Fully transparent background
        background.cornerRadius = 25f
        background.setStroke(3, Color.parseColor("#0000FF")) // Blue border
        setBackgroundDrawable(background)
        val padding = 40
        setPadding(padding, padding, padding, padding)

        earningsPerHourText = createMetricTextView()
        earningsPerKmText = createMetricTextView()
        netEarningsText = createMetricTextView()
        earningsPercentText = createMetricTextView()
        recommendationText = createRecommendationTextView()

        addView(earningsPerHourText)
        addView(earningsPerKmText)
        addView(netEarningsText)
        addView(earningsPercentText)
        addView(recommendationText)
    }

    private fun createMetricTextView(): TextView {
        return TextView(context).apply {
            textSize = 24f
            setTextColor(Color.parseColor("#2196F3")) // Blue text
            typeface = Typeface.SANS_SERIF
            setPadding(0, 10, 0, 10)
        }
    }

    private fun createRecommendationTextView(): TextView {
        return TextView(context).apply {
            textSize = 32f
            setTextColor(Color.parseColor("#2196F3")) // Blue text
            typeface = Typeface.DEFAULT_BOLD
            setPadding(0, 20, 0, 0)
            gravity = Gravity.CENTER
        }
    }

    fun show(metrics: TripMetrics, recommendation: String) {
        earningsPerHourText.text = "Ganancia por hora: ${metrics.earningsPerHour.format(2)}"
        earningsPerKmText.text = "Ganancias por KM: ${metrics.earningsPerKm.format(2)}"
        netEarningsText.text = "Ganancia neta: ${metrics.netEarnings.format(2)}"
        earningsPercentText.text = "Porcentaje de ganancia: ${metrics.earningsPercent.format(2)}%"

        recommendationText.text = recommendation
        when (recommendation) {
            "ACEPTAR" -> {
                recommendationText.setTextColor(Color.parseColor("#4CAF50")) // Green
                setBackgroundColor(Color.parseColor("#2200FF00")) // Light green transparent background
            }
            "RECHAZAR" -> {
                recommendationText.setTextColor(Color.parseColor("#F44336")) // Red
                setBackgroundColor(Color.parseColor("#22FF0000")) // Light red transparent background
            }
            else -> {
                recommendationText.setTextColor(Color.parseColor("#FFC107")) // Amber
                setBackgroundColor(Color.TRANSPARENT)
            }
        }

        if (parent == null) {
            windowManager.addView(this, layoutParams)
        }
    }

    fun hide() {
        if (parent != null) {
            windowManager.removeView(this)
        }
    }

    private fun Double.format(digits: Int) = "%.${digits}f".format(this)
}
