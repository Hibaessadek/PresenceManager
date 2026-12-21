package com.example.presencemanager

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class Tp07Activity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tp07)

        val btnValider = findViewById<Button>(R.id.btnValider)
        btnValider.setOnClickListener {
            Toast.makeText(this, "Appel validé (MaterialButton TP07)", Toast.LENGTH_SHORT).show()
        }
    }
}
