package com.example.login_ui

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class SignInActivity : AppCompatActivity() {

lateinit var databaseReference: DatabaseReference
companion object {
    const val KEY1 = "com.example.login_ui.email"
    const val KEY2 = "com.example.login_ui.userid"
    const val KEY3 = "com.example.login_ui.username"
}
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_sign_in)

        val signinbtn = findViewById<Button>(R.id.signinbtn)
        val username = findViewById<TextInputEditText>(R.id.findusername)
        
        signinbtn.setOnClickListener {
            val username1 = username.text.toString()
            if (username1.isEmpty()) {
                username.error = "Please enter username"
            }
            if (username1.isNotEmpty()) {
                readData(username1)

        }
    }
    }

    fun readData(username1: String) {

        databaseReference = FirebaseDatabase.getInstance().getReference("UserData")
        databaseReference.child(username1).get().addOnSuccessListener {
            if (it.exists()) {
                val email = it.child("email").value
                val userid = it.child("uid").value
                val username = it.child("name").value
                val intent = Intent(this, HomeActivity::class.java)
                intent.putExtra(KEY1, email.toString())
                intent.putExtra(KEY2, userid.toString())
                intent.putExtra(KEY3, username.toString())
                startActivity(intent)
            } else {
                android.widget.Toast.makeText(this, "User does not exist", android.widget.Toast.LENGTH_SHORT).show()
            }
        }
    }
}


