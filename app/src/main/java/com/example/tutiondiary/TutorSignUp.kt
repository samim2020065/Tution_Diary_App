package com.example.tutiondiary

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.tutiondiary.databinding.ActivityTutorSignUpBinding
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase

class TutorSignUp : AppCompatActivity() {

    private lateinit var binding: ActivityTutorSignUpBinding
    private lateinit var firebaseAuth: FirebaseAuth
    private lateinit var database: FirebaseDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityTutorSignUpBinding.inflate(layoutInflater)
        setContentView(binding.root)

        firebaseAuth = FirebaseAuth.getInstance()
        database = FirebaseDatabase.getInstance()

        binding.textView.setOnClickListener {
            startActivity(Intent(this, TutorLogIn::class.java))
        }

        binding.button1.setOnClickListener {
            val name = binding.name.text.toString()
            val email = binding.emailEt.text.toString()
            val pass = binding.passET.text.toString()
            val studentPass = binding.StudentPassEt.text.toString()

            if (name.isNotEmpty() && email.isNotEmpty() && pass.isNotEmpty() && studentPass.isNotEmpty()) {
                // Create user with email and password
                firebaseAuth.createUserWithEmailAndPassword(email, pass)
                    .addOnCompleteListener { task ->
                        if (task.isSuccessful) {
                            // Save additional user data to Realtime Database
                            val userId = firebaseAuth.currentUser!!.uid
                            val reference = database.reference.child("users").child(userId)

                            val userData = HashMap<String, Any>()
                            userData["name"] = name
                            userData["email"] = email
                            userData["studentPass"] = studentPass // Store studentPass

                            reference.setValue(userData)
                                .addOnSuccessListener {
                                    // Navigate to login activity upon successful sign-up
                                    startActivity(Intent(this, TutorLogIn::class.java))
                                    finish() // Finish current activity to prevent going back to sign-up screen
                                }
                                .addOnFailureListener { e ->
                                    // Handle failure to save user data
                                    Toast.makeText(
                                        this,
                                        "Failed to save user data: ${e.message}",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                }
                        } else {
                            // Handle sign-up failure
                            Toast.makeText(this, "Sign-up failed. Please try again later.", Toast.LENGTH_SHORT).show()
                        }
                    }
            } else {
                Toast.makeText(this, "Empty fields are not allowed!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}






