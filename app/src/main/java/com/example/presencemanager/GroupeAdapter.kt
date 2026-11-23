package com.example.presencemanager

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView

class GroupeAdapter(
    private val context: Context,
    private val listeGroupes: List<Groupe>
) : BaseAdapter() {

    override fun getCount(): Int {
        return listeGroupes.size
    }

    override fun getItem(position: Int): Any {
        return listeGroupes[position]
    }

    override fun getItemId(position: Int): Long {
        return position.toLong()
    }

    private class ViewHolder(
        val imgIcone: ImageView,
        val txtNom: TextView,
        val txtEffectif: TextView
    )

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view: View
        val holder: ViewHolder

        if (convertView == null) {
            view = LayoutInflater.from(context).inflate(R.layout.item_groupe, parent, false)
            holder = ViewHolder(
                imgIcone = view.findViewById(R.id.imgIconeGroupe),
                txtNom = view.findViewById(R.id.txtNomGroupe),
                txtEffectif = view.findViewById(R.id.txtEffectifGroupe)
            )
            view.tag = holder
        } else {
            view = convertView
            holder = view.tag as ViewHolder
        }

        val groupe = listeGroupes[position]
        holder.txtNom.text = groupe.nom
        holder.txtEffectif.text = "${groupe.effectif} stagiaires"
        holder.imgIcone.setImageResource(R.drawable.ic_groupes)

        return view
    }
}
