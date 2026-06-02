package com.example.splashsigninpage

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.textfield.TextInputEditText
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class page3 : AppCompatActivity() {

    lateinit var database :DatabaseReference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_page3)

        val btnsingup = findViewById<Button>(R.id.btnsignup)
        val btnsingin = findViewById<Button>(R.id.btnsignIN)
        val etmail = findViewById<TextInputEditText>(R.id.etmail)
        val etusername = findViewById<TextInputEditText>(R.id.etusername)
        val etphoneno = findViewById<TextInputEditText>(R.id.etphoneno)
        val etpassword = findViewById<TextInputEditText>(R.id.etpassword)

        btnsingin.setOnClickListener {
            val intent = Intent(this, SignInactivity::class.java)
            startActivity(intent)
        }

        btnsingup.setOnClickListener {

            val mail = etmail.text.toString()
            val username = etusername.text.toString()
            val phone = etphoneno.text.toString()
            val password = etpassword.text.toString()

            val user = User(mail,username,phone,password)

            database = FirebaseDatabase.getInstance().getReference("Users")
            database.child(username).setValue(user).addOnSuccessListener {

                etmail.text?.clear()
                etusername.text?.clear()
                etphoneno.text?.clear()
                etpassword.text?.clear()

                Toast.makeText(this,"Hurry!!! You've Registered on the App",Toast.LENGTH_SHORT).show()
            }.addOnFailureListener {
                Toast.makeText(this,"Failed",Toast.LENGTH_SHORT).show()
            }
        }
    }


}