package com.example.clientsoapandroidkotlinavecksoap

import android.os.Bundle
import android.text.InputType
import android.view.View
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.clientsoapandroidkotlinavecksoap.adapter.CompteAdapter
import com.example.clientsoapandroidkotlinavecksoap.databinding.ActivityMainBinding
import com.example.clientsoapandroidkotlinavecksoap.model.Compte
import com.example.clientsoapandroidkotlinavecksoap.model.TypeCompte
import com.example.clientsoapandroidkotlinavecksoap.service.SoapService
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var compteAdapter: CompteAdapter
    private val soapService = SoapService()
    private var comptesList = mutableListOf<Compte>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupRecyclerView()
        setupListeners()
        chargerTousLesComptes()
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.title = "Liste des Comptes"
    }

    private fun setupRecyclerView() {
        compteAdapter = CompteAdapter(
            comptesList,
            onModifierClickListener = { compte -> showModifierCompteDialog(compte) },
            onSupprimerClickListener = { compte -> showSupprimerCompteDialog(compte) }
        )
        binding.recyclerViewComptes.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = compteAdapter
        }
    }

    private fun setupListeners() {
        binding.btnChargerTous.setOnClickListener {
            chargerTousLesComptes()
        }

        binding.btnRechercher.setOnClickListener {
            val code = binding.etCodeCompte.text.toString().trim()
            if (code.isNotEmpty()) {
                rechercherCompte(code)
            } else {
                Toast.makeText(this, "Veuillez saisir un code", Toast.LENGTH_SHORT).show()
            }
        }
        
        binding.btnAjouter.setOnClickListener {
            showAjouterCompteDialog()
        }
    }

    private fun chargerTousLesComptes() {
        showLoading(true)
        
        lifecycleScope.launch {
            try {
                val comptes = soapService.getComptes()
                
                if (comptes.isNotEmpty()) {
                    comptesList.clear()
                    comptesList.addAll(comptes)
                    compteAdapter.notifyDataSetChanged()
                    showMessage(false)
                } else {
                    comptesList.clear()
                    compteAdapter.notifyDataSetChanged()
                    showMessage(true)
                }
            } catch (e: Exception) {
                e.printStackTrace()
                Toast.makeText(
                    this@MainActivity,
                    "Erreur: ${e.message}",
                    Toast.LENGTH_LONG
                ).show()
                showMessage(true)
            } finally {
                showLoading(false)
            }
        }
    }

    private fun rechercherCompte(code: String) {
        showLoading(true)
        
        lifecycleScope.launch {
            try {
                val compte = soapService.getCompteByCode(code)
                
                if (compte != null) {
                    comptesList.clear()
                    comptesList.add(compte)
                    compteAdapter.notifyDataSetChanged()
                    showMessage(false)
                } else {
                    comptesList.clear()
                    compteAdapter.notifyDataSetChanged()
                    showMessage(true)
                    Toast.makeText(
                        this@MainActivity,
                        "Compte non trouvé",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            } catch (e: Exception) {
                e.printStackTrace()
                Toast.makeText(
                    this@MainActivity,
                    "Erreur: ${e.message}",
                    Toast.LENGTH_LONG
                ).show()
                showMessage(true)
            } finally {
                showLoading(false)
            }
        }
    }
    
    private fun showAjouterCompteDialog() {
        val dialogView = layoutInflater.inflate(R.layout.dialog_compte, null)
        val editSolde = dialogView.findViewById<EditText>(R.id.editSolde)
        val radioGroupType = dialogView.findViewById<RadioGroup>(R.id.radioGroupType)
        val radioCourant = dialogView.findViewById<RadioButton>(R.id.radioCourant)
        val radioEpargne = dialogView.findViewById<RadioButton>(R.id.radioEpargne)
        
        editSolde.inputType = InputType.TYPE_CLASS_NUMBER or InputType.TYPE_NUMBER_FLAG_DECIMAL
        
        AlertDialog.Builder(this)
            .setTitle("Nouveau compte")
            .setView(dialogView)
            .setPositiveButton("Ajouter") { _, _ ->
                val solde = editSolde.text.toString().toDoubleOrNull()
                val typeCode = if (radioCourant.isChecked) "COURANT" else "EPARGNE"
                
                if (solde != null && solde >= 0) {
                    val typeCompte = if (typeCode == "COURANT") {
                        TypeCompte(1, "COURANT", "Compte Courant")
                    } else {
                        TypeCompte(2, "EPARGNE", "Compte Épargne")
                    }
                    
                    lifecycleScope.launch {
                        try {
                            val nouveauCompte = soapService.createCompte(solde, typeCompte)
                            comptesList.add(nouveauCompte)
                            compteAdapter.notifyDataSetChanged()
                            showMessage(false)
                            Toast.makeText(
                                this@MainActivity,
                                "Compte créé avec succès",
                                Toast.LENGTH_SHORT
                            ).show()
                        } catch (e: Exception) {
                            Toast.makeText(
                                this@MainActivity,
                                "Erreur: ${e.message}",
                                Toast.LENGTH_LONG
                            ).show()
                        }
                    }
                } else {
                    Toast.makeText(this, "Veuillez saisir un solde valide", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Annuler", null)
            .show()
    }
    
    private fun showModifierCompteDialog(compte: Compte) {
        val dialogView = layoutInflater.inflate(R.layout.dialog_compte, null)
        val editSolde = dialogView.findViewById<EditText>(R.id.editSolde)
        val radioGroupType = dialogView.findViewById<RadioGroup>(R.id.radioGroupType)
        val radioCourant = dialogView.findViewById<RadioButton>(R.id.radioCourant)
        val radioEpargne = dialogView.findViewById<RadioButton>(R.id.radioEpargne)
        
        editSolde.setText(compte.solde.toString())
        editSolde.inputType = InputType.TYPE_CLASS_NUMBER or InputType.TYPE_NUMBER_FLAG_DECIMAL
        
        if (compte.typeCompte.code == "COURANT") {
            radioCourant.isChecked = true
        } else {
            radioEpargne.isChecked = true
        }
        
        AlertDialog.Builder(this)
            .setTitle("Modifier le compte")
            .setView(dialogView)
            .setPositiveButton("Modifier") { _, _ ->
                val solde = editSolde.text.toString().toDoubleOrNull()
                val typeCode = if (radioCourant.isChecked) "COURANT" else "EPARGNE"
                
                if (solde != null && solde >= 0) {
                    val typeCompte = if (typeCode == "COURANT") {
                        TypeCompte(1, "COURANT", "Compte Courant")
                    } else {
                        TypeCompte(2, "EPARGNE", "Compte Épargne")
                    }
                    
                    val compteModifie = compte.copy(solde = solde, typeCompte = typeCompte)
                    
                    lifecycleScope.launch {
                        try {
                            if (soapService.updateCompte(compteModifie)) {
                                val index = comptesList.indexOfFirst { it.id == compte.id }
                                if (index >= 0) {
                                    comptesList[index] = compteModifie
                                    compteAdapter.notifyDataSetChanged()
                                    Toast.makeText(
                                        this@MainActivity,
                                        "Compte modifié avec succès",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                }
                            } else {
                                Toast.makeText(
                                    this@MainActivity,
                                    "Erreur lors de la modification",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                        } catch (e: Exception) {
                            Toast.makeText(
                                this@MainActivity,
                                "Erreur: ${e.message}",
                                Toast.LENGTH_LONG
                            ).show()
                        }
                    }
                } else {
                    Toast.makeText(this, "Veuillez saisir un solde valide", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Annuler", null)
            .show()
    }
    
    private fun showSupprimerCompteDialog(compte: Compte) {
        AlertDialog.Builder(this)
            .setTitle("Supprimer le compte")
            .setMessage("Voulez-vous vraiment supprimer ce compte ?")
            .setPositiveButton("Supprimer") { _, _ ->
                lifecycleScope.launch {
                    try {
                        if (soapService.deleteCompte(compte.id)) {
                            comptesList.removeAll { it.id == compte.id }
                            compteAdapter.notifyDataSetChanged()
                            if (comptesList.isEmpty()) {
                                showMessage(true)
                            }
                            Toast.makeText(
                                this@MainActivity,
                                "Compte supprimé avec succès",
                                Toast.LENGTH_SHORT
                            ).show()
                        } else {
                            Toast.makeText(
                                this@MainActivity,
                                "Erreur lors de la suppression",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    } catch (e: Exception) {
                        Toast.makeText(
                            this@MainActivity,
                            "Erreur: ${e.message}",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                }
            }
            .setNegativeButton("Annuler", null)
            .show()
    }

    private fun showLoading(show: Boolean) {
        binding.progressBar.visibility = if (show) View.VISIBLE else View.GONE
        binding.recyclerViewComptes.visibility = if (show) View.GONE else View.VISIBLE
        binding.btnChargerTous.isEnabled = !show
        binding.btnRechercher.isEnabled = !show
        binding.btnAjouter.isEnabled = !show
    }

    private fun showMessage(show: Boolean) {
        binding.tvMessage.visibility = if (show) View.VISIBLE else View.GONE
    }
}
