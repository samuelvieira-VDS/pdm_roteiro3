package com.example.aula_3

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)


        val bt: Button = findViewById<Button>(R.id.button);
        val edt: EditText = findViewById<EditText>(R.id.editTextText3);
        val resp: TextView = findViewById<TextView>(R.id.textView5);
        val img: ImageView = findViewById<ImageView>(R.id.imageView);
        val edt2: EditText = findViewById<EditText>(R.id.editTextText);

        val password: String = "123456";
        val username: String = "Samuel";


        bt.setOnClickListener {
            val text: String = edt.text.toString()
            val textPassword = edt2.text.toString()


            if (textPassword == password && text == username){
                resp.text = "Ola $text!"
                img.setImageResource(R.drawable.usuario)
            }
            else {
                resp.text = "Usuario ou senha incorretos"
            }


        }

    }
}