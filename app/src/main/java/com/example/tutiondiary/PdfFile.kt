package com.example.tutiondiary


data class PdfFile(val fileName : String , val downloadUrl : String){
    constructor() : this("","")
}
