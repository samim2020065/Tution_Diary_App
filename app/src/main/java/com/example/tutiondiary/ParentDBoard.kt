package com.example.tutiondiary

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View

class ParentDBoard : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_parent_dboard)
    }
    fun opennotices(view: View){
        val intent = Intent(this,ViewNotice::class.java)
        startActivity(intent)
    }

    fun openresult(view: View){
        val intent = Intent(this,AllPdfsActivity::class.java)
        startActivity(intent)
    }
}