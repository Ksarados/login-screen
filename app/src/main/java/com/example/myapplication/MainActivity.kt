package com.example.myapplication

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val helloText = findViewById<TextView>(R.id.loginHeader)
        val clickButton = findViewById<Button>(R.id.clickButton)

        clickButton.setOnClickListener {
            helloText.text = "Вы залогинились!"
        }
    }
}
