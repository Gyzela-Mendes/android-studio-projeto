package com.example.petshop

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton
import com.google.android.material.snackbar.Snackbar

class PetListFragment : Fragment(R.layout.fragment_pet_list) {

    private lateinit var adapter: PetAdapter
    private lateinit var txtEmptyState: TextView
    private lateinit var rvPets: RecyclerView

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        rvPets = view.findViewById(R.id.rvPets)
        txtEmptyState = view.findViewById(R.id.txtEmptyState)
        val btnNovoPet = view.findViewById<MaterialButton>(R.id.btnNovoPet)

        setupAdapter()

        btnNovoPet.setOnClickListener {
            findNavController().navigate(R.id.action_petListFragment_to_petFormFragment)
        }

        atualizarInterface()
    }

    private fun setupAdapter() {
        adapter = PetAdapter(
            pets = PetStore.listaPets,
            onPetClick = { pet ->
                val bundle = Bundle().apply { putString("petId", pet.id) }
                findNavController().navigate(R.id.action_petListFragment_to_petFormFragment, bundle)
            },
            onPetLongClick = { pet ->
                AlertDialog.Builder(requireContext())
                    .setTitle("Remover Pet")
                    .setMessage("Deseja realmente remover o pet ${pet.nome}? Esta ação não pode ser desfeita.")
                    .setPositiveButton("Remover") { _, _ ->
                        PetStore.listaPets.remove(pet)
                        atualizarInterface()
                        Snackbar.make(requireView(), "${pet.nome} foi removido com sucesso.", Snackbar.LENGTH_LONG).show()
                    }
                    .setNegativeButton("Cancelar", null)
                    .show()
            }
        )
        rvPets.adapter = adapter
    }

    private fun atualizarInterface() {
        adapter.notifyDataSetChanged()
        if (PetStore.listaPets.isEmpty()) {
            txtEmptyState.visibility = View.VISIBLE
            rvPets.visibility = View.GONE
        } else {
            txtEmptyState.visibility = View.GONE
            rvPets.visibility = View.VISIBLE
        }
    }
}