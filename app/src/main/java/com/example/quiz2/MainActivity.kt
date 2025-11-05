package com.example.coffeeapp

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val btnBuy = findViewById<Button>(R.id.btnBuyNow)
        val btnSmall = findViewById<Button>(R.id.btnSmall)
        val btnMedium = findViewById<Button>(R.id.btnMedium)
        val btnLarge = findViewById<Button>(R.id.btnLarge)

        btnBuy.setOnClickListener {
            Toast.makeText(this, "Added to cart!", Toast.LENGTH_SHORT).show()
        }

        btnSmall.setOnClickListener {
            resetSizeButtons()
            btnSmall.setBackgroundResource(R.drawable.size_button_selected)
        }

        btnMedium.setOnClickListener {
            resetSizeButtons()
            btnMedium.setBackgroundResource(R.drawable.size_button_selected)
        }

        btnLarge.setOnClickListener {
            resetSizeButtons()
            btnLarge.setBackgroundResource(R.drawable.size_button_selected)
        }
    }

    private fun resetSizeButtons() {
        findViewById<Button>(R.id.btnSmall).setBackgroundResource(R.drawable.size_button_selector)
        findViewById<Button>(R.id.btnMedium).setBackgroundResource(R.drawable.size_button_selector)
        findViewById<Button>(R.id.btnLarge).setBackgroundResource(R.drawable.size_button_selector)
    }
}
