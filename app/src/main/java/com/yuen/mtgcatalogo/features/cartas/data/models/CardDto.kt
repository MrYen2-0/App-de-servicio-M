package com.yuen.mtgcatalogo.features.cartas.data.models

import com.google.gson.annotations.SerializedName

data class CardsResponse(
    @SerializedName("cards") val cards: List<CardDto>
)

data class CardDto(
    @SerializedName("id") val id: String?,
    @SerializedName("name") val name: String?,
    @SerializedName("manaCost") val manaCost: String?,
    @SerializedName("type") val type: String?,
    @SerializedName("rarity") val rarity: String?,
    @SerializedName("text") val text: String?,
    @SerializedName("power") val power: String?,
    @SerializedName("toughness") val toughness: String?,
    @SerializedName("imageUrl") val imageUrl: String?,
    @SerializedName("set") val set: String?,
    @SerializedName("setName") val setName: String?,
    @SerializedName("colors") val colors: List<String>?,
    @SerializedName("artist") val artist: String?
)