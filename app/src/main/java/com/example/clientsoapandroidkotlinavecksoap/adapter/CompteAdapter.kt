package com.example.clientsoapandroidkotlinavecksoap.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.clientsoapandroidkotlinavecksoap.R
import com.example.clientsoapandroidkotlinavecksoap.model.Compte
import java.text.SimpleDateFormat
import java.util.Locale

class CompteAdapter(
    private val comptes: List<Compte>,
    private val onModifierClickListener: (Compte) -> Unit,
    private val onSupprimerClickListener: (Compte) -> Unit
) : RecyclerView.Adapter<CompteAdapter.CompteViewHolder>() {

    private val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())

    class CompteViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val numeroCompteTextView: TextView = itemView.findViewById(R.id.tvNumeroCompte)
        val soldeTextView: TextView = itemView.findViewById(R.id.tvSolde)
        val typeCompteTextView: TextView = itemView.findViewById(R.id.tvTypeCompte)
        val dateTextView: TextView = itemView.findViewById(R.id.tvDate)
        val btnModifier: Button = itemView.findViewById(R.id.btnModifier)
        val btnSupprimer: Button = itemView.findViewById(R.id.btnSupprimer)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CompteViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_compte, parent, false)
        return CompteViewHolder(view)
    }

    override fun onBindViewHolder(holder: CompteViewHolder, position: Int) {
        val compte = comptes[position]
        holder.numeroCompteTextView.text = "Compte N° ${compte.id}"
        holder.soldeTextView.text = "${compte.solde} DH"
        holder.typeCompteTextView.text = compte.typeCompte.code
        holder.dateTextView.text = dateFormat.format(compte.dateCreation)
        
        holder.btnModifier.setOnClickListener {
            onModifierClickListener(compte)
        }
        
        holder.btnSupprimer.setOnClickListener {
            onSupprimerClickListener(compte)
        }
    }

    override fun getItemCount(): Int = comptes.size
}

