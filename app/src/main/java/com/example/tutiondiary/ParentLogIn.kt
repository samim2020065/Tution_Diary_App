package com.example.tutiondiary

import android.animation.ObjectAnimator
import android.content.Intent
import android.os.Bundle
import android.view.animation.DecelerateInterpolator
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.tutiondiary.databinding.ActivityParentLogInBinding


class ParentLogIn : AppCompatActivity() {

    private lateinit var binding: ActivityParentLogInBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityParentLogInBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.parentbut1.setOnClickListener {

            val name = binding.parentnEt.text.toString()
            val phone = binding.parentPhEt.text.toString()


            if (name.isNotEmpty() && phone.isNotEmpty()) {
                if (name.length >= 4 && phone.length == 11) {
                    Toast.makeText(this, "Sign In Successful.", Toast.LENGTH_SHORT).show()
                    val intent = Intent(this, ParentDBoard::class.java)
                    startActivity(intent)

                } else {
                    Toast.makeText(this, "Wrong Information", Toast.LENGTH_SHORT).show()
                }
            }else {
                Toast.makeText(this, "Empty Fields Are Not Allowed !", Toast.LENGTH_SHORT).show()
            }

        }
    }
}
