package com.yuen.mtgcatalogo.features.cartas.data.mapper

import com.yuen.mtgcatalogo.features.cartas.data.models.CardDto
import com.yuen.mtgcatalogo.features.cartas.domain.entities.Card

object CardMapper {

    fun fromDto(dto: CardDto): Card {
        return Card(
            id = dto.id ?: "",
            name = dto.name ?: "Sin nombre",
            manaCost = dto.manaCost ?: "",
            type = dto.type ?: "Desconocido",
            rarity = dto.rarity ?: "",
            text = dto.text ?: "",
            power = dto.power ?: "",
            toughness = dto.toughness ?: "",
            imageUrl = dto.imageUrl?.replace("http://", "https://") ?: "",
            setName = dto.setName ?: "",
            colors = dto.colors ?: emptyList(),
            artist = dto.artist ?: "",
            notes = ""
        )
    }

    fun fromDtoList(dtos: List<CardDto>): List<Card> {
        return dtos.mapNotNull { dto ->
            if (dto.imageUrl != null) fromDto(dto) else null
        }
    }

    fun toDto(card: Card): CardDto {
        return CardDto(
            id = card.id,
            name = card.name,
            manaCost = card.manaCost,
            type = card.type,
            rarity = card.rarity,
            text = card.text,
            power = card.power,
            toughness = card.toughness,
            imageUrl = card.imageUrl,
            set = null,
            setName = card.setName,
            colors = card.colors,
            artist = card.artist
        )
    }
}