package com.example.rogov_pr31_v4

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.SeekBar
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.rogov_pr31_v4.Bank

class CreditCalculator : AppCompatActivity() {

    private lateinit var seekBar: SeekBar
    private lateinit var creditTermEditText: EditText
    private lateinit var calculateButton: Button
    private lateinit var monthlyPaymentText: TextView

    private var creditAmount: Int = 50000
    private var creditTerm: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.credit_calculator)
        initializeViews()
        setupSeekBar()
        setupCalculateButton()
    }
    private fun initializeViews() {
        seekBar = findViewById(R.id.seekBar)
        creditTermEditText = findViewById(R.id.creditTermEditText)
        calculateButton = findViewById(R.id.calculateButton)
        monthlyPaymentText = findViewById(R.id.monthlyPaymentText)
    }

    private fun setupSeekBar() {
        seekBar.max = 100000
        seekBar.min = 30000
        seekBar.progress = 50000

        seekBar.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                creditAmount = progress
            }

            override fun onStartTrackingTouch(seekBar: SeekBar?) {}

            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })
    }

    fun backToMain(view: View){
        val intent = Intent(this, Bank::class.java)
        startActivity(intent)
        finish()
    }

    private fun setupCalculateButton() {
        calculateButton.setOnClickListener {
            val termText = creditTermEditText.text.toString()

            if (termText.isNotEmpty()) {
                creditTerm = termText.toInt()

                if (creditTerm > 0) {
                    val monthlyPayment = calculateMonthlyPayment()
                    monthlyPaymentText.text = String.format("%.2f тыс. руб.", monthlyPayment)

                    // Переход на экран расчета
                    val intent = Intent(this, Calculate::class.java).apply {
                        putExtra("MONTHLY_PAYMENT", monthlyPayment)
                        putExtra("CREDIT_AMOUNT", creditAmount)
                        putExtra("CREDIT_TERM", creditTerm)
                    }
                    startActivity(intent)
                } else {
                    Toast.makeText(this, "Срок кредита должен быть больше 0", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(this, "Введите срок кредита", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun calculateMonthlyPayment(): Double {
        return when {
            creditTerm <= 12 -> {
                (creditAmount / creditTerm) + (creditAmount * 0.059)
            }
            creditTerm <= 24 -> {
                (creditAmount / creditTerm) + (creditAmount * 0.059)
            }
            else -> {
                val firstYearPayment = (creditAmount / 12) + (creditAmount * 0.059)
                val paidInFirstYear = firstYearPayment * 12
                val remainingAmount = creditAmount - paidInFirstYear
                val remainingMonths = creditTerm - 12
                firstYearPayment + ((remainingAmount / remainingMonths) + (remainingAmount * 0.042))
            }
        }
    }
}