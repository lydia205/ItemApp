package com.example.itemapp

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    // Companion object allows Screen Two to read these exact same arrays
    companion object {
        val itemNames = arrayOfNulls<String>(10)
        val categories = arrayOfNulls<String>(10)
        val quantities = IntArray(10)
        val comments = arrayOfNulls<String>(10)
        var counter = 0
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        override fun onCreate(savedInstanceState: Bundle?) {
            super.onCreate(savedInstanceState)
            setContentView(R.layout.activity_main)

            // Link UI components
            val edtName = findViewById<EditText>(R.id.edtName)
            val edtCategory = findViewById<EditText>(R.id.edtCategory)
            val edtQuantity = findViewById<EditText>(R.id.edtQuantity)
            val edtComments = findViewById<EditText>(R.id.edtComments)

            val btnAdd = findViewById<Button>(R.id.btnAdd)
            val btnGoToScreen2 = findViewById<Button>(R.id.btnGoToScreen2)
            val btnExit = findViewById<Button>(R.id.btnExit)
            val txtStatus = findViewById<TextView>(R.id.txtStatus)

            // 1. ADD TO PACKING LIST BUTTON
            btnAdd.setOnClickListener {
                // Error Handling: Check if inputs are empty
                if (edtName.text.isEmpty() || edtCategory.text.isEmpty() || edtQuantity.text.isEmpty()) {
                    txtStatus.text = "Error: Please fill in Name, Category, and Quantity!"
                } else if (counter >= 10) {
                    txtStatus.text = "Error: Packing list is completely full!"
                } else {
                    // Grab text values
                    val name = edtName.text.toString()
                    val category = edtCategory.text.toString()
                    val qty = edtQuantity.text.toString().toInt()
                    val comment = edtComments.text.toString()

// Save across parallel arrays at the exact same index
                    itemNames[counter] = name
                    categories[counter] = category
                    quantities[counter] = qty
                    comments[counter] = comment

                    counter++ // Move global pointer forward
                    txtStatus.text = "$name added to list!"

// Clear fields for the next item
                    edtName.text.clear()
                    edtCategory.text.clear()
                    edtQuantity.text.clear()
                    edtComments.text.clear()
                }
            }

// 2. NAVIGATE TO SCREEN TWO
            btnGoToScreen2.setOnClickListener {
                val intent = Intent(this, Screen2Activity::class.java)
                startActivity(intent)
            }

// 3. EXIT THE APP
            btnExit.setOnClickListener {
                finishAffinity() // Safely closes the entire application structure
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

// Link UI components
        val edtName = findViewById<EditText>(R.id.edtName)
        val edtCategory = findViewById<EditText>(R.id.edtCategory)
        val edtQuantity = findViewById<EditText>(R.id.edtQuantity)
        val edtComments = findViewById<EditText>(R.id.edtComments)

        val btnAdd = findViewById<Button>(R.id.btnAdd)
        val btnGoToScreen2 = findViewById<Button>(R.id.btnGoToScreen2)
        val btnExit = findViewById<Button>(R.id.btnExit)
        val txtStatus = findViewById<TextView>(R.id.txtStatus)

// 1. ADD TO PACKING LIST BUTTON
        btnAdd.setOnClickListener {
// Error Handling: Check if inputs are empty
            if (edtName.text.isEmpty() || edtCategory.text.isEmpty() || edtQuantity.text.isEmpty()) {
                txtStatus.text = "Error: Please fill in Name, Category, and Quantity!"
            } else if (counter >= 10) {
                txtStatus.text = "Error: Packing list is completely full!"
            } else {
// Grab text values
                val name = edtName.text.toString()
                val category = edtCategory.text.toString()
                val qty = edtQuantity.text.toString().toInt()
                val comment = edtComments.text.toString()

// Save across parallel arrays at the exact same index
                itemNames[counter] = name
                categories[counter] = category
                quantities[counter] = qty
                comments[counter] = comment

                counter++ // Move global pointer forward
                txtStatus.text = "$name added to list!"

// Clear fields for the next item
                edtName.text.clear()
                edtCategory.text.clear()
                edtQuantity.text.clear()
                edtComments.text.clear()
            }
        }

// 2. NAVIGATE TO SCREEN TWO
        btnGoToScreen2.setOnClickListener {
            val intent = Intent(this, Screen2Activity::class.java)
            startActivity(intent)
        }

// 3. EXIT THE APP
        btnExit.setOnClickListener {
            finishAffinity() // Safely closes the entire application structure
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