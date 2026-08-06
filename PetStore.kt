package com.example.petshop


import java.util.UUID

// Modelo de dados (Aula 9 e 15)
data class Pet(
    val id: String,
    var nome: String,
    var especie: String,
    var idade: Int
)

// Banco de dados em memória temporário
object PetStore {
    val listaPets = mutableListOf<Pet>()

    init {
        // Dados iniciais para o usuário não ver uma tela totalmente em branco logo de cara
        listaPets.add(Pet(UUID.randomUUID().toString(), "Thor", "Cão", 3))
        listaPets.add(Pet(UUID.randomUUID().toString(), "Mia", "Gato", 2))
    }
}