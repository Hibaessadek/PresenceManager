package com.example.presencemanager

import android.content.res.ColorStateList
import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class StagiaireAdapter(
    private val listeStagiaires: MutableList<Stagiaire>,
    private val onPresenceChanged: () -> Unit
) : RecyclerView.Adapter<StagiaireAdapter.ViewHolder>() {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val txtNom: TextView = itemView.findViewById(R.id.txtNom)
        val btnPresent: Button = itemView.findViewById(R.id.btnPresent)
        val btnAbsent: Button = itemView.findViewById(R.id.btnAbsent)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_stagiaire, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val stagiaire = listeStagiaires[position]
        holder.txtNom.text = stagiaire.nom

        when (stagiaire.presence) {
            true -> {
                holder.btnPresent.backgroundTintList = ColorStateList.valueOf(Color.parseColor("#26734D"))
                holder.btnPresent.setTextColor(Color.WHITE)
                holder.btnAbsent.backgroundTintList = ColorStateList.valueOf(Color.parseColor("#FCECEC"))
                holder.btnAbsent.setTextColor(Color.parseColor("#B45353"))
            }
            false -> {
                holder.btnPresent.backgroundTintList = ColorStateList.valueOf(Color.parseColor("#E8F5EE"))
                holder.btnPresent.setTextColor(Color.parseColor("#26734D"))
                holder.btnAbsent.backgroundTintList = ColorStateList.valueOf(Color.parseColor("#B45353"))
                holder.btnAbsent.setTextColor(Color.WHITE)
            }
            null -> {
                holder.btnPresent.backgroundTintList = ColorStateList.valueOf(Color.parseColor("#E8F5EE"))
                holder.btnPresent.setTextColor(Color.parseColor("#26734D"))
                holder.btnAbsent.backgroundTintList = ColorStateList.valueOf(Color.parseColor("#FCECEC"))
                holder.btnAbsent.setTextColor(Color.parseColor("#B45353"))
            }
        }

        holder.btnPresent.setOnClickListener {
            stagiaire.presence = true
            notifyItemChanged(position)
            onPresenceChanged()
        }

        holder.btnAbsent.setOnClickListener {
            stagiaire.presence = false
            notifyItemChanged(position)
            onPresenceChanged()
        }
    }

    override fun getItemCount(): Int = listeStagiaires.size

    fun tousPresents() {
        for (stagiaire in listeStagiaires) {
            stagiaire.presence = true
        }
        notifyDataSetChanged()
        onPresenceChanged()
    }
}
