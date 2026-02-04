package com.example.tutiondiary

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val but1= findViewById<Button>(R.id.bu1)
        val but2= findViewById<Button>(R.id.bu2)
        val but3= findViewById<Button>(R.id.bu3)
        but1.setOnClickListener{
            val  intent = Intent(this,TutorLogIn::class.java)
            startActivity(intent)
        }
        but2.setOnClickListener{
            val  intent = Intent(this,StudentLogIn::class.java)
            startActivity(intent)
        }
        but3.setOnClickListener{
            val  intent = Intent(this,ParentLogIn::class.java)
            startActivity(intent)
        }
    }
}