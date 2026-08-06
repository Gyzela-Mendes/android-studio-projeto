package com.example.petshop

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.ProgressBar
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout
import java.util.UUID

class PetFormFragment : Fragment(R.layout.fragment_pet_form) {

    private var petEdicaoId: String? = null

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val tilNome = view.findViewById<TextInputLayout>(R.id.tilNome)
        val edtNome = view.findViewById<TextInputEditText>(R.id.edtNome)
        val tilEspecie = view.findViewById<TextInputLayout>(R.id.tilEspecie)
        val edtEspecie = view.findViewById<TextInputEditText>(R.id.edtEspecie)
        val tilIdade = view.findViewById<TextInputLayout>(R.id.tilIdade)
        val edtIdade = view.findViewById<TextInputEditText>(R.id.edtIdade)
        val btnSalvar = view.findViewById<MaterialButton>(R.id.btnSalvar)
        val progressSalvar = view.findViewById<ProgressBar>(R.id.progressSalvar)

        petEdicaoId = arguments?.getString("petId")

        // Modo Edição (U)
        if (petEdicaoId != null) {
            val pet = PetStore.listaPets.find { it.id == petEdicaoId }
            pet?.let {
                edtNome.setText(it.nome)
                edtEspecie.setText(it.especie)
                edtIdade.setText(it.idade.toString())
                btnSalvar.text = "Atualizar Dados"
            }
        }

        btnSalvar.setOnClickListener {
            tilNome.error = null
            tilEspecie.error = null
            tilIdade.error = null

            val nome = edtNome.text.toString().trim()
            val especie = edtEspecie.text.toString().trim()
            val idadeTexto = edtIdade.text.toString().trim()

            // Prevenção de Erros (Aula 13)
            if (nome.isEmpty()) {
                tilNome.error = "O nome do pet é obrigatório."
                return@setOnClickListener
            }
            if (especie.isEmpty()) {
                tilEspecie.error = "Informe a espécie do animal."
                return@setOnClickListener
            }
            val idade = idadeTexto.toIntOrNull()
            if (idade == null || idade < 0) {
                tilIdade.error = "Insira uma idade válida."
                return@setOnClickListener
            }

            // Ativa o feedback de carregamento (Aula 16)
            btnSalvar.isEnabled = false
            progressSalvar.visibility = View.VISIBLE

            Handler(Looper.getMainLooper()).postDelayed({
                if (petEdicaoId != null) {
                    // Atualiza registro existente (Update)
                    val pet = PetStore.listaPets.find { it.id == petEdicaoId }
                    pet?.apply {
                        this.nome = nome
                        this.especie = especie
                        this.idade = idade
                    }
                } else {
                    // Cria novo registro (Create)
                    val novoPet = Pet(UUID.randomUUID().toString(), nome, especie, idade)
                    PetStore.listaPets.add(novoPet)
                }
                findNavController().popBackStack()
            }, 1200)
        }
    }
}