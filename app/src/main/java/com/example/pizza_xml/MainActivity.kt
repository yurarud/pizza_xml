package com.example.pizza_xml

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

class MainActivity : AppCompatActivity() {

    // Базові ціни за розмір (грн)
    private val basePrices = mapOf(
        0 to 149.0, // Мала
        1 to 199.0, // Середня
        2 to 249.0  // Велика
    )

    // Вартість кожного топінгу (грн)
    private val toppingPrice = 25.0

    // Доставка (фіксована)
    private val deliveryFee = 60.0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val spSize = findViewById<Spinner>(R.id.spSize)
        val chCheese = findViewById<CheckBox>(R.id.chCheese)
        val chPepperoni = findViewById<CheckBox>(R.id.chPepperoni)
        val chMushrooms = findViewById<CheckBox>(R.id.chMushrooms)
        val chOlives = findViewById<CheckBox>(R.id.chOlives)
        val swDelivery = findViewById<Switch>(R.id.swDelivery)
        val btnCalc = findViewById<Button>(R.id.btnCalc)
        val tvResult = findViewById<TextView>(R.id.tvResult)

        btnCalc.setOnClickListener {
            val sizeIndex = spSize.selectedItemPosition
            val base = basePrices[sizeIndex] ?: 0.0

            val toppingsCount = listOf(
                chCheese.isChecked,
                chPepperoni.isChecked,
                chMushrooms.isChecked,
                chOlives.isChecked
            ).count { it }

            val toppingsCost = toppingsCount * toppingPrice
            val delivery = if (swDelivery.isChecked) deliveryFee else 0.0
            val total = base + toppingsCost + delivery

            tvResult.text = getString(R.string.price, total).format(Locale("uk"))
        }
    }
}
