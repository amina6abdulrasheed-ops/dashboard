package com.example.shesecure

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        val usernameTv = findViewById<TextView>(R.id.tvUsername)
        val emailTv = findViewById<TextView>(R.id.tvEmail)
        val phoneTv = findViewById<TextView>(R.id.tvPhone)
        val logoutBtn = findViewById<Button>(R.id.btnLogout)

        val sharedPref: SharedPreferences =
            getSharedPreferences("UserData", MODE_PRIVATE)

        usernameTv.text = "Username: " + sharedPref.getString("username", "")
        emailTv.text = "Email: " + sharedPref.getString("email", "")
        phoneTv.text = "Phone: " + sharedPref.getString("phone", "")

        logoutBtn.setOnClickListener {
            sharedPref.edit().putBoolean("isLoggedIn", false).apply()

            val intent = Intent(this, LoginActivity::class.java)
            intent.flags =
                Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
        }
    }
}
