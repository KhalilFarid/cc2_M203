package com.example.cc2_m203_khalil_farid

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.TextView

class GroupeAdapter(private val context: Context, private val groupes: List<Groupe>):BaseAdapter(){
    override fun getCount(): Int = groupes.size
    override fun getItem(position: Int): Groupe = groupes[position]
    override fun getItemId(position: Int): Long = position.toLong()
    private class ViewHolder(val code: TextView, val effectif: TextView)
    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val row: View
        val holder: ViewHolder
        if (convertView == null) {
            row = LayoutInflater.from(context).inflate(R.layout.item_groupe, parent, false)
            holder = ViewHolder(row.findViewById(R.id.txtCode), row.findViewById(R.id.txtEffectif))
            row.tag = holder
        } else {
            row = convertView
            holder = row.tag as ViewHolder }
        val groupe = getItem(position)
        holder.code.text = groupe.code
        holder.effectif.text = "${groupe.effectif}"
        return row
    }
}