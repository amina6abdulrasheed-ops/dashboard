package com.example.shesecure

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class ForgotPasswordActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_forgot_password)

        val phoneEt = findViewById<EditText>(R.id.etPhone)
        val sendOtpBtn = findViewById<MaterialButton>(R.id.btnVerify)

        val sharedPref: SharedPreferences =
            getSharedPreferences("UserData", MODE_PRIVATE)

        sendOtpBtn.setOnClickListener {

            val enteredPhone = phoneEt.text.toString().trim()
            val savedPhone = sharedPref.getString("phone", "")

            if (enteredPhone.isEmpty()) {
                phoneEt.error = "Enter phone number"
                phoneEt.requestFocus()
                return@setOnClickListener
            }

            if (enteredPhone != savedPhone) {
                Toast.makeText(this, "Phone number not registered", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // MOCK OTP
            val otp = (1000..9999).random().toString()

            Toast.makeText(this, "OTP is: $otp", Toast.LENGTH_LONG).show()

            val intent = Intent(this, OtpActivity::class.java)
            intent.putExtra("otp", otp)
            startActivity(intent)
        }
    }
}
