package com.example.multiscreenapp

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class Order : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_order)

        val tVOrder = findViewById<TextView>(R.id.tVOrder)
        val orderOfCustomer = intent.getStringExtra(MainActivity.KEY)

        tVOrder.text = """
            ✅ Order Placed 😊
            
            Your Order:
            $orderOfCustomer
        """.trimIndent()
    }
}
