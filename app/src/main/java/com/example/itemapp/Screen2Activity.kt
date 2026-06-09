package com.example.itemapp

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Screen2Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_screen2)

        val btnDisplayAll = findViewById<Button>(R.id.btnDisplayAll)
        val btnDisplayFiltered = findViewById<Button>(R.id.btnDisplayFiltered)
        val btnReturn = findViewById<Button>(R.id.btnReturn)
        val txtDisplayResult = findViewById<TextView>(R.id.txtDisplayResult)

// 1. DISPLAY ALL ITEMS USING A WHILE LOOP
        btnDisplayAll.setOnClickListener {
            if (MainActivity.counter == 0) {
                txtDisplayResult.text = "Your packing list is empty."
            } else {
                var output = "--- Full Packing List ---\n"
                var i = 0

                while (i < MainActivity.counter) {
                    output += "Item: ${MainActivity.itemNames[i]} | " +
                            "Cat: ${MainActivity.categories[i]} | " +
                            "Qty: ${MainActivity.quantities[i]} | " +
                            "Note: ${MainActivity.comments[i]}\n\n"
                    i++
                }
                txtDisplayResult.text = output
            }
        }

// 2. FILTER DISPLAY (Quantity >= 2) USING A WHILE LOOP
        btnDisplayFiltered.setOnClickListener {
            if (MainActivity.counter == 0) {
                txtDisplayResult.text = "Your packing list is empty."
            } else {
                var output = "--- Items with Quantity 2 or More ---\n"
                var i = 0
                var foundAny = false

                while (i < MainActivity.counter) {
// Check conditional filter constraint
                    if (MainActivity.quantities[i] >= 2) {
                        output += "Item: ${MainActivity.itemNames[i]} (Qty: ${MainActivity.quantities[i]})\n"
                        foundAny = true
                    }
                    i++
                }

                if (!foundAny) {
                    output += "No items match this condition."
                }
                txtDisplayResult.text = output
            }
        }

// 3. RETURN TO MAIN SCREEN
        btnReturn.setOnClickListener {
            finish() // Destroys Screen Two and takes you right back to Screen One
        }
    }
}




ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}