package com.example.teoritam2

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

const val PESAN = "com.jagongoding.aplikasipertama.PESAN"

class MainActivity: AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        supportActionBar?.title = "Aplikasi Pertama"
    }

    fun kirimPesan(view: View) {
        val editText = findViewById<EditText>(R.id.editText)
        val pesan = editText.text.toString()
        val intent = Intent(this, DisplayMessageActivity::class.java)
        intent.putExtra(PESAN, pesan)
        startActivity(intent)
    }
}
