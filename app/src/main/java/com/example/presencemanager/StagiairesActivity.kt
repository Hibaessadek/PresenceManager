package com.example.presencemanager

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class StagiairesActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_stagiaires)

        val rvStagiaires = findViewById<RecyclerView>(R.id.rvStagiaires)

        val stagiaires = mutableListOf(
            Stagiaire("Salma Benali", true),
            Stagiaire("Youssef Amrani", false),
            Stagiaire("Aya El Idrissi", true),
            Stagiaire("Omar Alaoui", true),
            Stagiaire("Hassan Tazi", false),
            Stagiaire("Fatima Zahra Mansouri", true)
        )

        rvStagiaires.layoutManager = LinearLayoutManager(this)
        rvStagiaires.adapter = StagiaireAdapter(stagiaires) {
            // Callback présence mise à jour
        }
    }
}
