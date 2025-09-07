package com.example.meuterceiroapp

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.meuterceiroapp.R.id.imageView

class MainActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId", "ResourceType")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val textoPrincipal: TextView = findViewById(R.id.textView)
        val editText: EditText = findViewById(R.id.editTextText)
        val imageView: ImageView = findViewById(imageView)

        val meubotao: Button = findViewById(R.id.button)

        meubotao.setOnClickListener {
            val nome = editText.text.toString()
            textoPrincipal.text="Bem vindo, ${nome}"
            imageView.setImageResource(R.id.imageView)
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}