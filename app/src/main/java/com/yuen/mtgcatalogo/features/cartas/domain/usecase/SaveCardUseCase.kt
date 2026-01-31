package com.yuen.mtgcatalogo.features.cartas.domain.usecase

import com.yuen.mtgcatalogo.features.cartas.domain.entities.Card
import com.yuen.mtgcatalogo.features.cartas.domain.repository.CardRepository

class SaveCardUseCase(private val repository: CardRepository) {
    suspend operator fun invoke(card: Card): Result<Card> {
        return repository.saveCardToCollection(card)
    }
}