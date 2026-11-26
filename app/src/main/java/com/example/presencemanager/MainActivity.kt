package com.example.presencemanager

import android.content.Intent
import android.os.Bundle
import android.text.method.LinkMovementMethod
import android.text.util.Linkify
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnCommencer = findViewById<Button>(R.id.btnCommencer)

        btnCommencer.setOnClickListener {
            val intention = Intent(this, DashboardActivity::class.java)
            startActivity(intention)
        }

        val txtFooter = findViewById<TextView>(R.id.txtFooter)

        txtFooter.setOnClickListener {
            afficherInfosDeveloppeur()
        }
    }

    fun afficherInfosDeveloppeur() {
        val message = """
            Application : PrésenceManager
            Version : 1.0
            Développeur : Hiba Essadek
            GitHub : https://github.com/Hibaessadek/PresenceManager
        """.trimIndent()

        val tvMessage = TextView(this).apply {
            text = message
            textSize = 15f
            setPadding(60, 40, 60, 20)
            Linkify.addLinks(this, Linkify.WEB_URLS)
            movementMethod = LinkMovementMethod.getInstance()
        }

        AlertDialog.Builder(this)
            .setTitle("Informations du développeur")
            .setView(tvMessage)
            .setPositiveButton("OK", null)
            .setNegativeButton("Annuler", null)
            .show()
    }
}
