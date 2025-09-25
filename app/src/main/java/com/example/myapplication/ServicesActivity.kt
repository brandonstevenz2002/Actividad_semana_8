package com.example.myapplication

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class ServicesActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_services)

        val btnBack: Button = findViewById(id = R.id.btnBack)
        btnBack.setOnClickListener {finish() }
    }
}