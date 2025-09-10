package com.example.rogov_pr31_v4

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.SeekBar
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlin.jvm.java

class Bank : AppCompatActivity() {

    private lateinit var login: EditText
    private lateinit var password: EditText
    private lateinit var sharedPreferences: SharedPreferences

    private val PREFS_NAME = "BankPrefs"
    private val KEY_LOGIN = "login"
    private val KEY_PASSWORD = "password"
    private val KEY_REMEMBER_ME = "remember_me"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.bank)

        login = findViewById(R.id.login)
        password = findViewById(R.id.password)
        sharedPreferences = getSharedPreferences(PREFS_NAME, MODE_PRIVATE)
        loadSavedCredentials()
    }

    fun sign_in(view: View) {
        if (login.text.toString().isNotEmpty() && password.text.toString().isNotEmpty()) {
            saveCredentials()
            val intent = Intent(this@Bank, CreditCalculator::class.java)
            startActivity(intent)
            finish()
        } else {
            AlertDialog.Builder(this)
                .setTitle("Ошибка")
                .setMessage("Заполните поля")
                .setPositiveButton("Ok", null)
                .create()
                .show()
        }
    }

    private fun saveCredentials() {
        val editor = sharedPreferences.edit()
        editor.putString(KEY_LOGIN, login.text.toString())
        editor.putString(KEY_PASSWORD, password.text.toString())
        editor.putBoolean(KEY_REMEMBER_ME, true)
        editor.apply()
    }

    private fun loadSavedCredentials() {
        val rememberMe = sharedPreferences.getBoolean(KEY_REMEMBER_ME, false)

        if (rememberMe) {
            val savedLogin = sharedPreferences.getString(KEY_LOGIN, "")
            val savedPassword = sharedPreferences.getString(KEY_PASSWORD, "")

            login.setText(savedLogin)
            password.setText(savedPassword)
        }
    }
}