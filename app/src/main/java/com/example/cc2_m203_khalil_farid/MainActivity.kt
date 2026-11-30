package com.example.cc2_m203_khalil_farid

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val groupes = listOf(
            Groupe("DEVAM201", 24), Groupe("DEVAM202", 22),
            Groupe("DEVAM203", 26), Groupe("DEVAM204", 23)
        )
        val stagiaires = listOf(
            Stagiaire(1, "farid", "khalil", true),
            Stagiaire(2, "deghay", "hatem"),
            Stagiaire(13, "el badi ", "rayane", true),
            Stagiaire(4, "zeradi", "mehdi"),
            Stagiaire(5, "wdghiri", "omar", true),
            Stagiaire(6, "milodi", "huisen")

        )
        val adapter = GroupeAdapter(this, groupes)

    }
}