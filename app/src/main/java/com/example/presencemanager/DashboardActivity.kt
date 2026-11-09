package com.example.presencemanager

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.text.method.LinkMovementMethod
import android.text.util.Linkify
import android.view.GestureDetector
import android.view.MotionEvent
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.card.MaterialCardView

class DashboardActivity : AppCompatActivity() {

    @SuppressLint("ClickableViewAccessibility")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        val cardGroupes = findViewById<MaterialCardView>(R.id.cardGroupes)
        val cardAppel = findViewById<MaterialCardView>(R.id.cardAppel)
        val cardHistorique = findViewById<MaterialCardView>(R.id.cardHistorique)
        val cardStatistiques = findViewById<MaterialCardView>(R.id.cardStatistiques)
        val imgProfil = findViewById<ImageView>(R.id.imgProfil)
        val txtFooterDashboard = findViewById<TextView>(R.id.txtFooterDashboard)

        // Clics simples sur les quatre cartes
        cardGroupes.setOnClickListener {
            val intent = Intent(this, GroupesActivity::class.java)
            startActivity(intent)
        }

        cardAppel.setOnClickListener {
            val intent = Intent(this, AppelActivity::class.java)
            startActivity(intent)
        }

        cardHistorique.setOnClickListener {
            val intent = Intent(this, HistoriqueActivity::class.java)
            startActivity(intent)
        }

        cardStatistiques.setOnClickListener {
            val intent = Intent(this, StatistiquesActivity::class.java)
            startActivity(intent)
        }

        // Appui long sur deux cartes uniquement
        cardGroupes.setOnLongClickListener {
            Toast.makeText(this, "Groupes : sélectionner ou consulter les groupes", Toast.LENGTH_SHORT).show()
            true
        }

        cardAppel.setOnLongClickListener {
            Toast.makeText(this, "Faire l'appel : démarrer une séance", Toast.LENGTH_SHORT).show()
            true
        }

        // Double-clic sur l'icône du profil
        val gestureDetector = GestureDetector(this, object : GestureDetector.SimpleOnGestureListener() {
            override fun onDown(e: MotionEvent): Boolean {
                return true
            }

            override fun onDoubleTap(e: MotionEvent): Boolean {
                AlertDialog.Builder(this@DashboardActivity)
                    .setTitle("À propos de PrésenceManager")
                    .setMessage("Application de gestion des présences — Version 1.0")
                    .setPositiveButton("OK", null)
                    .show()
                return true
            }
        })

        imgProfil.setOnTouchListener { v, event ->
            if (event.action == MotionEvent.ACTION_UP) {
                v.performClick()
            }
            gestureDetector.onTouchEvent(event)
        }

        // Information du développeur sur txtFooterDashboard
        txtFooterDashboard.setOnClickListener {
            afficherInfosDeveloppeur()
        }
    }

    fun afficherInfosDeveloppeur() {
        val message = """
            Application : PrésenceManager
            Version : 1.0
            Développeur : Hibatallah Essdek
            GitHub : https://github.com/VOTRE_IDENTIFIANT/PresenceManager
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
            .show()
    }
}
