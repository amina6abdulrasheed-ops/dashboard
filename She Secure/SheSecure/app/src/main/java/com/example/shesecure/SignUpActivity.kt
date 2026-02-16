package com.example.shesecure

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class SignUpActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sign_up)

        val username = findViewById<EditText>(R.id.etUsername)
        val password = findViewById<EditText>(R.id.etPassword)
        val phone = findViewById<EditText>(R.id.etPhone)
        val registerBtn = findViewById<Button>(R.id.btnSignUp)

        val sharedPref: SharedPreferences =
            getSharedPreferences("UserData", MODE_PRIVATE)

        registerBtn.setOnClickListener {

            val user = username.text.toString().trim()
            val pass = password.text.toString().trim()
            val ph = phone.text.toString().trim()

            if (user.isEmpty() || pass.isEmpty() || ph.isEmpty()) {
                Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show()
            } else {

                sharedPref.edit()
                    .putString("username", user)
                    .putString("password", pass)
                    .putString("phone", ph)
                    .apply()

                Toast.makeText(this, "Sign Up Successful", Toast.LENGTH_SHORT).show()

                startActivity(Intent(this, LoginActivity::class.java))
                finish()
            }
        }
    }
}
