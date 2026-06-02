package com.example.splashsigninpage

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class WelcomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_welcome)

        val mail = intent.getStringExtra(SignInactivity.KEY1)
        val user = intent.getStringExtra(SignInactivity.KEY2)
        val phone = intent.getStringExtra(SignInactivity.KEY3)

        val welcomeText = findViewById<TextView>(R.id.tVWelcome)
        val mailText = findViewById<TextView>(R.id.tvusername)
        val phoneText = findViewById<TextView>(R.id.tvphoneno)

        welcomeText.text = "Welcome $mail"
        mailText.text = "Username : $user"
        phoneText.text = "Phone No : $phone"

    }
}