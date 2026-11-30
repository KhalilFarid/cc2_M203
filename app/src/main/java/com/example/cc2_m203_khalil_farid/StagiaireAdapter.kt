package com.example.cc2_m203_khalil_farid


import android.view.View
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class StagiaireAdapter(private val stagiaires:List<Stagiaire>):RecyclerView
{
    class StagiaireViewHolde(view:View):RecyclerView.ViewHolder(view){
        val txtName = view.findViewById<TextView>(R.id.txtNom)
        val txtPrenom = view.findViewById<TextView>(R.id.txtPrenom)
    }
    override fun getItemCount(): Int {
        return stagiaires.size
    }
}


