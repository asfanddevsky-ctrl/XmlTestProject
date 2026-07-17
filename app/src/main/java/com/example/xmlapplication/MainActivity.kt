package com.example.xmlapplication

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.setPadding

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }




        val txtView = findViewById<TextView>(R.id.txt12)
        txtView.text = "Dynamic Value"



        val editText = findViewById<EditText>(R.id.txtfirst)
        val editText2 = findViewById<EditText>(R.id.txtsecond)

        val btn = findViewById<Button>(R.id.btnmain)

        btn.setOnClickListener {
            val value1 = editText.text .toString()
            val value2 = editText2.text .toString()
            val result = value1.toInt() + value2.toInt()

            txtView.text = result.toString()
        }




    }
}