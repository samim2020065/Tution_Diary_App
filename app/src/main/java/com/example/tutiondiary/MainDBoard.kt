package com.example.tutiondiary

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View


class MainDBoard : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main_dboard)

    }

    fun opennotices(view: View){
        val intent = Intent(this,Notice::class.java)
        startActivity(intent)
    }

    fun openresult(view: View){
        val intent = Intent(this,OpenResult::class.java)
        startActivity(intent)
    }
    fun uploadnotes(view: View){
        val intent = Intent(this,UploadNotes::class.java)
        startActivity(intent)
    }

    fun viewnotes(view: View){
        val intent = Intent(this,ViewNotes::class.java)
        startActivity(intent)
    }
    fun uploadassignment(view: View){
        val intent = Intent(this,UploadAssignment::class.java)
        startActivity(intent)
    }

    fun viewassignment(view: View){
        val intent = Intent(this,ViewAssignment::class.java)
        startActivity(intent)
    }


}