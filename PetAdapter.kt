package com.example.petshop

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class PetAdapter(
    private val pets: List<Pet>,
    private val onPetClick: (Pet) -> Unit,
    private val onPetLongClick: (Pet) -> Unit
) : RecyclerView.Adapter<PetAdapter.PetViewHolder>() {

    class PetViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val txtNomePet: TextView = view.findViewById(R.id.txtNomePet)
        val txtEspeciePet: TextView = view.findViewById(R.id.txtEspeciePet)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PetViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_pet, parent, false)
        return PetViewHolder(view)
    }

    override fun onBindViewHolder(holder: PetViewHolder, position: Int) {
        val pet = pets[position]
        holder.txtNomePet.text = pet.nome
        holder.txtEspeciePet.text = pet.especie

        holder.itemView.setOnClickListener { onPetClick(pet) }
        holder.itemView.setOnLongClickListener {
            onPetLongClick(pet)
            true
        }
    }

    override fun getItemCount() = pets.size
}
