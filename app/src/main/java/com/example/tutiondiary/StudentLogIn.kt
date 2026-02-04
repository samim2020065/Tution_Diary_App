package com.example.tutiondiary

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import com.example.tutiondiary.databinding.ActivityStudentLogInBinding

class StudentLogIn : AppCompatActivity() {

    private lateinit var binding: ActivityStudentLogInBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityStudentLogInBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.Stbutton.setOnClickListener{

            val name =binding.StnameEt.text.toString()
            val email = binding.StemailEt.text.toString()
            val pass= binding.StpassET.text.toString()

            if(name.isNotEmpty() && email.isNotEmpty() && pass.isNotEmpty())
            {
                if(pass=="SUSTCSE20"){
                    val intent = Intent(this,StudentDesh::class.java)
                    startActivity(intent)
                }
                else{
                    Toast.makeText(this, "Wrong Password", Toast.LENGTH_SHORT).show()
                }

            }else{
                Toast.makeText(this,"Empty Fields Are Not Allowed !" , Toast.LENGTH_SHORT).show()
            }
        }

    }
}
