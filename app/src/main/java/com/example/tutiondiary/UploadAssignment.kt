package com.example.tutiondiary


import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.documentfile.provider.DocumentFile

import com.example.tutiondiary.databinding.ActivityUploadAssignmentBinding
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.storage.FirebaseStorage
import com.google.firebase.storage.StorageReference

class UploadAssignment : AppCompatActivity() {


    private lateinit var binding: ActivityUploadAssignmentBinding
    private var pdfFileUri: Uri? = null
    private lateinit var storageReference: StorageReference
    private lateinit var databaseReference: DatabaseReference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        init()
        initClickListeners()

    }

    private fun init() {
        binding = ActivityUploadAssignmentBinding.inflate(layoutInflater)
        setContentView(binding.root)

        storageReference = FirebaseStorage.getInstance().reference.child("assignment")
        databaseReference = FirebaseDatabase.getInstance().reference.child("assignment")

    }

    private fun initClickListeners() {
        binding.selectPdfButto.setOnClickListener {
            launcher.launch("application/pdf")
        }
        binding.uploadBtn.setOnClickListener {
            if (pdfFileUri != null) {
                uploadPdfFileToFirebase()
            } else {
                Toast.makeText(this, "Please select pdf first", Toast.LENGTH_SHORT).show()
            }
        }
        binding.showAllBt.setOnClickListener {
            val intent = Intent(this, ViewAssignment::class.java)
            startActivity(intent)
        }
    }

    private val launcher = registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        pdfFileUri = uri
        val fileName = uri?.let { DocumentFile.fromSingleUri(this, it)?.name }
        binding.fileNam.text = fileName.toString()
    }

    private fun uploadPdfFileToFirebase() {

        val fileName = binding.fileNam.text.toString()
        val mStorageRef = storageReference.child("${System.currentTimeMillis()}/$fileName")

        pdfFileUri?.let { uri ->
            mStorageRef.putFile(uri).addOnSuccessListener {
                mStorageRef.downloadUrl.addOnSuccessListener { downloadUri ->

                    val pdfFile = PdfFil(fileName, downloadUri.toString())
                    databaseReference.push().key?.let { pushKey ->
                        databaseReference.child(pushKey).setValue(pdfFile)
                            .addOnSuccessListener {

                                pdfFileUri = null
                                binding.fileNam.text =
                                    resources.getString(R.string.no_pdf_file_selected_yet)
                                Toast.makeText(this, "Uploaded Successfully", Toast.LENGTH_SHORT)
                                    .show()

                                if (binding.progressBa.isShown)
                                    binding.progressBa.visibility = View.GONE

                            }.addOnFailureListener { err ->
                                Toast.makeText(this, err.message.toString(), Toast.LENGTH_SHORT)
                                    .show()

                                if (binding.progressBa.isShown)
                                    binding.progressBa.visibility = View.GONE
                            }
                    }
                }
            }.addOnProgressListener { uploadTask ->

                val uploadingPercent = uploadTask.bytesTransferred * 100 / uploadTask.totalByteCount
                binding.progressBa.progress = uploadingPercent.toInt()
                if (!binding.progressBa.isShown)
                    binding.progressBa.visibility = View.VISIBLE

            }.addOnFailureListener { err ->
                if (binding.progressBa.isShown)
                    binding.progressBa.visibility = View.GONE

                Toast.makeText(this, err.message.toString(), Toast.LENGTH_SHORT)
                    .show()
            }
        }
    }

}