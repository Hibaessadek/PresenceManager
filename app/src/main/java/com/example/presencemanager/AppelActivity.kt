package com.example.presencemanager

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class AppelActivity : AppCompatActivity() {

    private lateinit var listeStagiaires: MutableList<Stagiaire>
    private lateinit var adapter: StagiaireAdapter

    private lateinit var txtPresents: TextView
    private lateinit var txtAbsents: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_appel)

        txtPresents = findViewById(R.id.txtPresents)
        txtAbsents = findViewById(R.id.txtAbsents)

        val recycler = findViewById<RecyclerView>(R.id.recyclerStagiaires)

        // Liste des 13 stagiaires demandés
        listeStagiaires = mutableListOf(
            Stagiaire("ABKHICH ABDELBADIAE"),
            Stagiaire("AFARIATE HANAN"),
            Stagiaire("BELGHMAN ABDELGHAFOUR"),
            Stagiaire("BEN MASSAOUD AHMED ADAM"),
            Stagiaire("BENAZZOUZA ILIAS"),
            Stagiaire("BOUDAHYR ZAKARIA"),
            Stagiaire("BOUHAMIDI FARAH"),
            Stagiaire("EL OTMANI HAFSA"),
            Stagiaire("EL YAAKOUBI AYMEN"),
            Stagiaire("ELFERGANI LAMYAA"),
            Stagiaire("ELHAIRCHE MOHAMED"),
            Stagiaire("ESSADEK HIBATALLAH"),
            Stagiaire("HMIDATE MEHDI")
        )

        adapter = StagiaireAdapter(listeStagiaires) {
            actualiserCompteurs()
        }

        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = adapter

        findViewById<Button>(R.id.btnTousPresents).setOnClickListener {
            adapter.tousPresents()
        }

        findViewById<Button>(R.id.btnAnnuler).setOnClickListener {
            finish()
        }

        findViewById<Button>(R.id.btnValider).setOnClickListener {
            val presents = listeStagiaires.count { it.presence == true }
            val absents = listeStagiaires.count { it.presence == false }
            val nonDefinis = listeStagiaires.count { it.presence == null }

            if (nonDefinis > 0) {
                Toast.makeText(
                    this,
                    "Veuillez marquer tous les stagiaires.",
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                Toast.makeText(
                    this,
                    "Appel validé : $presents présents, $absents absents",
                    Toast.LENGTH_LONG
                ).show()

                finish()
            }
        }

        actualiserCompteurs()
    }

    private fun actualiserCompteurs() {
        val presents = listeStagiaires.count { it.presence == true }
        val absents = listeStagiaires.count { it.presence == false }

        txtPresents.text = "Présents : $presents"
        txtAbsents.text = "Absents : $absents"
    }
}
