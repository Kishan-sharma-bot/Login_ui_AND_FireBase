package com.example.login_ui

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

lateinit var database: DatabaseReference

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val signupbtn = findViewById<Button>(R.id.button)
        val nameET = findViewById<EditText>(R.id.username)
        val emailET = findViewById<EditText>(R.id.useremail)
        val uidET = findViewById<EditText>(R.id.uuid)

        signupbtn.setOnClickListener {
            val name = nameET.text.toString()
            val email = emailET.text.toString()
            val uid = uidET.text.toString()

            val user = userData(name, email, uid)
            database = FirebaseDatabase.getInstance().getReference("UserData")
            database.child(uid).setValue(user).addOnSuccessListener {
                Toast.makeText(this, "Successfully saved", Toast.LENGTH_SHORT).show()
                nameET.text.clear()
                emailET.text.clear()
                uidET.text.clear()
            }.addOnFailureListener {
                Toast.makeText(this, "Failed", Toast.LENGTH_SHORT).show()
            }
        }
        val loginbtn = findViewById<TextView>(R.id.textView2)
        loginbtn.setOnClickListener {
            val intent = android.content.Intent(this, SignInActivity::class.java)
            startActivity(intent)
        }
    }
}
