package com.yuen.mtgcatalogo.features.cartas.domain.usecase

import com.yuen.mtgcatalogo.features.cartas.domain.entities.Card
import com.yuen.mtgcatalogo.features.cartas.domain.repository.CardRepository

class UpdateCardNotesUseCase(private val repository: CardRepository) {
    suspend operator fun invoke(cardId: String, notes: String): Result<Card> {
        return repository.updateCardNotes(cardId, notes)
    }
}