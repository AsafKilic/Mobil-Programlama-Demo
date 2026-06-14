package com.example.qa_demo

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val input = findViewById<EditText>(R.id.editTextInside)
        val button = findViewById<Button>(R.id.calculateButton)
        val result = findViewById<TextView>(R.id.resultText)

        button.setOnClickListener {
            val metin = input.text.toString()
            result.text = "Karakter Sayısı: ${metin.length}"
        }
    }
}