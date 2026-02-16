package com.example.shesecure

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    private lateinit var sharedPref: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        sharedPref = getSharedPreferences("UserData", MODE_PRIVATE)

        // 🔥 AUTO LOGIN CHECK
        val isLoggedIn = sharedPref.getBoolean("isLoggedIn", false)

        if (isLoggedIn) {
            startActivity(Intent(this, DashboardActivity::class.java))
            finish()
            return
        }

        val usernameEt = findViewById<EditText>(R.id.etUsername)
        val passwordEt = findViewById<EditText>(R.id.etPassword)
        val loginBtn = findViewById<Button>(R.id.btnLogin)
        val signUpText = findViewById<TextView>(R.id.tvSignUp)
        val forgotText = findViewById<TextView>(R.id.tvForgotPassword)

        loginBtn.setOnClickListener {

            val enteredUsername = usernameEt.text.toString().trim()
            val enteredPassword = passwordEt.text.toString().trim()

            val savedUsername = sharedPref.getString("username", null)
            val savedPassword = sharedPref.getString("password", null)

            if (savedUsername == null || savedPassword == null) {
                Toast.makeText(this, "Please Sign Up first", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (enteredUsername == savedUsername &&
                enteredPassword == savedPassword
            ) {

                // ✅ SAVE LOGIN STATE
                sharedPref.edit().putBoolean("isLoggedIn", true).apply()

                Toast.makeText(this, "Login Successful", Toast.LENGTH_SHORT).show()

                startActivity(Intent(this, DashboardActivity::class.java))
                finish()

            } else {
                Toast.makeText(this, "Invalid Username or Password", Toast.LENGTH_SHORT).show()
            }
        }

        signUpText.setOnClickListener {
            startActivity(Intent(this, SignUpActivity::class.java))
        }

        forgotText.setOnClickListener {
            startActivity(Intent(this, ForgotPasswordActivity::class.java))
        }
    }
}
