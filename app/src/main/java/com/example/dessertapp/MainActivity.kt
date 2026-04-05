package com.example.dessertapp

import android.content.Intent
import android.os.Bundle
import android.view.Gravity
import android.view.ViewGroup
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

data class Dessert(val name: String, val price: Int, val image: Int)

// ---------------- MAIN SCREEN ----------------
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            layoutParams = ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT
            )
        }

        val title = TextView(this).apply {
            text = "Welcome to Dessert Clicker 🍰"
            textSize = 24f
            gravity = Gravity.CENTER
        }

        val button = Button(this).apply {
            text = "Start"
        }

        layout.addView(title)
        layout.addView(button)

        setContentView(layout)

        button.setOnClickListener {
            startActivity(Intent(this, DessertActivity::class.java))
        }
    }
}

// ---------------- DESSERT SCREEN ----------------
class DessertActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(20, 20, 20, 20)
            layoutParams = ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT
            )
        }

        val image = ImageView(this).apply {
            setImageResource(R.drawable.cupcake)
            layoutParams = LinearLayout.LayoutParams(400, 400)
        }

        val name = TextView(this).apply {
            text = "CupCake"
            textSize = 22f
        }


        val price = TextView(this).apply {
            text = "Price: ₹100"
            textSize = 18f
        }

        val btnCake = Button(this).apply { text = "CupCake" }
        val btnDonut = Button(this).apply { text = "Donut" }
        val btnIce = Button(this).apply { text = "Ice Cream" }

        layout.addView(image)
        layout.addView(name)
        layout.addView(price)
        layout.addView(btnCake)
        layout.addView(btnDonut)
        layout.addView(btnIce)

        setContentView(layout)

        val desserts = listOf(
            Dessert("CupCake", 100, R.drawable.cupcake),
            Dessert("Donut", 50, R.drawable.donut),
            Dessert("Ice Cream", 80, R.drawable.icecream)
        )

        fun show(d: Dessert) {
            image.setImageResource(d.image)
            name.text = d.name
            price.text = "Price: ₹${d.price}"
        }

        btnCake.setOnClickListener { show(desserts[0]) }
        btnDonut.setOnClickListener { show(desserts[1]) }
        btnIce.setOnClickListener { show(desserts[2]) }
    }
}