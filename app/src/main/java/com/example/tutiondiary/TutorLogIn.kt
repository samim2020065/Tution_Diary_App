package com.example.tutiondiary



import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import com.example.tutiondiary.databinding.ActivityTutorLogInBinding
import com.example.tutiondiary.databinding.ActivityTutorSignUpBinding
import com.google.firebase.auth.FirebaseAuth

class TutorLogIn : AppCompatActivity() {

    private lateinit var binding: ActivityTutorLogInBinding
    private lateinit var firebaseAuth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityTutorLogInBinding.inflate(layoutInflater)
        setContentView(binding.root)
        firebaseAuth = FirebaseAuth.getInstance()
        binding.textV.setOnClickListener {
            val intent = Intent(this,TutorSignUp::class.java)
            startActivity(intent)
        }

        binding.button13.setOnClickListener{

            val email = binding.temailEt.text.toString()
            val pass= binding.tpassET.text.toString()


            if( email.isNotEmpty() && pass.isNotEmpty() )
            {
                firebaseAuth.signInWithEmailAndPassword(email,pass).addOnCompleteListener{
                    if(it.isSuccessful){
                        val intent =Intent(this,MainDBoard::class.java)
                        startActivity(intent)

                    }else{
                        Toast.makeText(this,"Wrong Information", Toast.LENGTH_SHORT).show()
                    }
                }
            }else{
                Toast.makeText(this,"Empty Fields Are Not Allowed !" , Toast.LENGTH_SHORT).show()
            }
        }
    }
}
