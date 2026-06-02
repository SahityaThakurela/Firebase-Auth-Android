package com.example.splashsigninpage

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import androidx.appcompat.app.AppCompatActivity



class MainActivity : AppCompatActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        Handler().postDelayed({
            val intent = Intent(this, page3::class.java)
            startActivity(intent)
            finish()
        },1500)


    }
}

//Toast.makeText(this,"Hurry!!! You've Registered on the App",Toast.LENGTH_SHORT).show()
//Toast.makeText(this,"Failed",Toast.LENGTH_SHORT).show()