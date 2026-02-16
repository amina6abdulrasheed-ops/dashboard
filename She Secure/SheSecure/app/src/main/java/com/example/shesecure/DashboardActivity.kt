package com.example.shesecure

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class DashboardActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        val profileImage = findViewById<ImageView>(R.id.profileImage)

        profileImage.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }
    }
}
