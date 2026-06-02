package com.example.splashsigninpage

import android.content.Intent
import android.os.Bundle

import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class SignInactivity : AppCompatActivity() {

    private lateinit var databaseReference: DatabaseReference
    companion object{
        const val KEY1 = "com.example.splashsigninpage.SignInactivity.mail"
        const val KEY2 = "com.example.splashsigninpage.SignInactivity.username"
        const val KEY3 = "com.example.splashsigninpage.SignInactivity.phone"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sign_inactivity)

        val btnsignIN = findViewById<Button>(R.id.btnsignIN2)
        val ettextinput = findViewById<TextInputEditText>(R.id.etusername2)

        btnsignIN.setOnClickListener {
            val Usernamestring_singin = ettextinput.text.toString()
            if(Usernamestring_singin.isNotEmpty()) {
                readData(Usernamestring_singin)
            }
            else{
                Toast.makeText(this,"Please enter the usernamae", Toast.LENGTH_SHORT).show()
            }

        }
    }

    private fun readData (xyz : String){
        databaseReference = FirebaseDatabase.getInstance().getReference("Users")

        databaseReference.child(xyz).get().addOnSuccessListener {
            //check wheather it actually exits of not
            if (it.exists()){
                //welcome user in your
                val email = it.child("email").value
                val nameuser = it.child("username").value
                val phone = it.child("phone").value

                val intentWelcome = Intent(this, WelcomeActivity::class.java)

                intentWelcome.putExtra(KEY1,email.toString())
                intentWelcome.putExtra(KEY2,nameuser.toString())
                intentWelcome.putExtra(KEY3,phone.toString())

                startActivity(intentWelcome)
            }
            else{
                Toast.makeText(this,"User Doesn't Exist", Toast.LENGTH_SHORT).show()
            }
        }.addOnFailureListener {
            Toast.makeText(this,"Something went Wrong", Toast.LENGTH_SHORT).show()
        }

    }
}