package com.example.presencemanager

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class GroupesActivity : AppCompatActivity() {

    private lateinit var lvGroupes: ListView
    private lateinit var btnArrayAdapter: Button
    private lateinit var btnBaseAdapter: Button

    // Liste simple de noms de groupes pour ArrayAdapter
    private val nomsGroupes = listOf(
        "DEVAM201", "DEVAM202", "DEVAM203", "DEVAM204", "DEVAM205",
        "DEVAM206", "DEVAM207", "DEVAM208", "DEVAM209", "DEVAM210"
    )

    // Liste d'objets Groupe pour BaseAdapter
    private val listeObjetsGroupes = listOf(
        Groupe("DEVAM201", 25),
        Groupe("DEVAM202", 30),
        Groupe("DEVAM203", 22),
        Groupe("DEVAM204", 28),
        Groupe("DEVAM205", 26),
        Groupe("DEVAM206", 24),
        Groupe("DEVAM207", 29),
        Groupe("DEVAM208", 27),
        Groupe("DEVAM209", 31),
        Groupe("DEVAM210", 23)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_groupes)

        lvGroupes = findViewById(R.id.lvGroupes)
        btnArrayAdapter = findViewById(R.id.btnArrayAdapter)
        btnBaseAdapter = findViewById(R.id.btnBaseAdapter)

        btnArrayAdapter.setOnClickListener {
            afficherAvecArrayAdapter()
        }

        btnBaseAdapter.setOnClickListener {
            afficherAvecBaseAdapter()
        }

        // Mode BaseAdapter par défaut au démarrage
        afficherAvecBaseAdapter()
    }

    private fun afficherAvecArrayAdapter() {
        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            nomsGroupes
        )
        lvGroupes.adapter = adapter

        lvGroupes.setOnItemClickListener { _, _, position, _ ->
            val nomGroupe = nomsGroupes[position]
            Toast.makeText(this, "Groupe : $nomGroupe", Toast.LENGTH_SHORT).show()
        }
    }

    private fun afficherAvecBaseAdapter() {
        val adapter = GroupeAdapter(this, listeObjetsGroupes)
        lvGroupes.adapter = adapter

        lvGroupes.setOnItemClickListener { _, _, position, _ ->
            val groupe = listeObjetsGroupes[position]
            AlertDialog.Builder(this)
                .setTitle("Information du Groupe")
                .setMessage("Nom : ${groupe.nom}\nEffectif : ${groupe.effectif} stagiaires")
                .setPositiveButton("OK", null)
                .setNegativeButton("Annuler", null)
                .show()
        }
    }
}
