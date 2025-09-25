package com.example.myapplication

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnAbout: Button = findViewById(id = R.id.btnAbout)
        val btnServices: Button = findViewById(id = R.id.btnServices)

        btnAbout.setOnClickListener {
            val intent = Intent(packageContext = this, cls = AboutActivity::class.java)
            startActivity(intent)
        }

        btnServices.setOnClickListener {
            val intent = Intent(packageContext = this, cls = AboutActivity::class.java)
            startActivity(intent)
        }
    }
}
