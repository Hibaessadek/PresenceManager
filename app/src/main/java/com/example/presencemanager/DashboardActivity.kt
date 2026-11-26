package com.example.presencemanager

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.text.method.LinkMovementMethod
import android.text.util.Linkify
import android.view.GestureDetector
import android.view.Menu
import android.view.MenuItem
import android.view.MotionEvent
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.view.ActionMode
import androidx.appcompat.widget.PopupMenu
import com.google.android.material.card.MaterialCardView

class DashboardActivity : AppCompatActivity() {

    private var actionMode: ActionMode? = null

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

        val btnCab = findViewById<Button>(R.id.btnCab)
        val btnPopup = findViewById<Button>(R.id.btnPopup)

        // Clics simples sur les quatre cartes (TP03)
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

        // Appui long sur deux cartes uniquement (TP03)
        cardGroupes.setOnLongClickListener {
            Toast.makeText(this, "Groupes : sélectionner ou consulter les groupes", Toast.LENGTH_SHORT).show()
            true
        }

        cardAppel.setOnLongClickListener {
            Toast.makeText(this, "Faire l'appel : démarrer une séance", Toast.LENGTH_SHORT).show()
            true
        }

        // Double-clic sur l'icône du profil (TP03)
        val gestureDetector = GestureDetector(this, object : GestureDetector.SimpleOnGestureListener() {
            override fun onDown(e: MotionEvent): Boolean {
                return true
            }

            override fun onDoubleTap(e: MotionEvent): Boolean {
                AlertDialog.Builder(this@DashboardActivity)
                    .setTitle("À propos de PrésenceManager")
                    .setMessage("Application de gestion des présences — Version 1.0")
                    .setPositiveButton("OK", null)
                    .setNegativeButton("Annuler", null)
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

        // Information du développeur sur txtFooterDashboard (TP03)
        txtFooterDashboard.setOnClickListener {
            afficherInfosDeveloppeur()
        }

        // --- TP04 : Programmation du bouton CAB ---
        btnCab.setOnClickListener {
            if (actionMode == null) {
                actionMode = startSupportActionMode(object : ActionMode.Callback {
                    override fun onCreateActionMode(mode: ActionMode, menu: Menu): Boolean {
                        mode.menuInflater.inflate(R.menu.menu_cab_dashboard, menu)
                        mode.title = "Mode CAB"
                        return true
                    }

                    override fun onPrepareActionMode(mode: ActionMode, menu: Menu): Boolean {
                        return false
                    }

                    override fun onActionItemClicked(mode: ActionMode, item: MenuItem): Boolean {
                        return when (item.itemId) {
                            R.id.action_afficher -> {
                                AlertDialog.Builder(this@DashboardActivity)
                                    .setTitle("Action CAB")
                                    .setMessage("Action Afficher exécutée.")
                                    .setPositiveButton("OK", null)
                                    .setNegativeButton("Annuler", null)
                                    .show()
                                true
                            }
                            R.id.action_terminer -> {
                                mode.finish()
                                true
                            }
                            else -> false
                        }
                    }

                    override fun onDestroyActionMode(mode: ActionMode) {
                        actionMode = null
                    }
                })
            }
        }

        // --- TP04 : Programmation du bouton Pop-up ---
        btnPopup.setOnClickListener { view ->
            val popup = PopupMenu(this, view)
            popup.menuInflater.inflate(R.menu.menu_popup_dashboard, popup.menu)
            popup.setOnMenuItemClickListener { menuItem ->
                when (menuItem.itemId) {
                    R.id.action_ouvrir_groupes -> {
                        val intent = Intent(this, GroupesActivity::class.java)
                        startActivity(intent)
                        true
                    }
                    R.id.action_informations -> {
                        AlertDialog.Builder(this)
                            .setTitle("PrésenceManager")
                            .setMessage("Menu contextuel flottant du tableau de bord.")
                            .setPositiveButton("OK", null)
                            .setNegativeButton("Annuler", null)
                            .show()
                        true
                    }
                    else -> false
                }
            }
            popup.show()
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
