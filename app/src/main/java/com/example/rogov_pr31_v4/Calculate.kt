package com.example.rogov_pr31_v4

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlin.jvm.java

class Calculate : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.calculate)

        val monthlyPayment = intent.getDoubleExtra("MONTHLY_PAYMENT", 0.0)
        val creditAmount = intent.getIntExtra("CREDIT_AMOUNT", 0)
        val creditTerm = intent.getIntExtra("CREDIT_TERM", 0)

        val srokTextView = findViewById<TextView>(R.id.srokTextView)
        val sumTextView = findViewById<TextView>(R.id.sumTextView)
        val ejTextView = findViewById<TextView>(R.id.ejTextView)
        val registerButton = findViewById<Button>(R.id.registerButton)

        sumTextView.text = String.format(
            "Сумма кредита: %d",
            creditAmount
        )
        srokTextView.text = String.format(
            "Срок кредита: %d",
            creditTerm
        )
        ejTextView.text = String.format(
            "Ежемесячный платеж: %.2f",
            monthlyPayment
        )

        registerButton.setOnClickListener {
            val intent = Intent(this, Bank::class.java)
            startActivity(intent)
            finish()
        }
    }
}