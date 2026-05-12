package com.example.teoritam2

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.teoritam2.MainActivity

class DisplayMessageActivity: AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_display_message)
        val pesan = intent.getStringExtra(PESAN)
        val textView = findViewById<TextView>(R.id.textView).apply{
            text = pesan
        }
        supportActionBar?.title = "Pesan"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
    }
    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
