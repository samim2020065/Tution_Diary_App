package com.example.tutiondiary

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View

class StudentDesh : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_student_desh)
    }


    fun opennotices(view: View){
        val intent = Intent(this,ViewNotice::class.java)
        startActivity(intent)
    }

    fun openresult(view: View){
        val intent = Intent(this,AllPdfsActivity::class.java)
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

}