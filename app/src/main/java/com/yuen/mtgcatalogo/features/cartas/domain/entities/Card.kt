package com.yuen.mtgcatalogo.features.cartas.domain.entities

data class Card(
    val id: String,
    val name: String,
    val manaCost: String,
    val type: String,
    val rarity: String,
    val text: String,
    val power: String,
    val toughness: String,
    val imageUrl: String,
    val setName: String,
    val colors: List<String>,
    val artist: String,
    val notes: String = ""
)