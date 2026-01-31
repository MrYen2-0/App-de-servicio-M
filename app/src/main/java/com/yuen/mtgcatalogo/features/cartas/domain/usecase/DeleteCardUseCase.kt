package com.yuen.mtgcatalogo.features.cartas.domain.usecase

import com.yuen.mtgcatalogo.features.cartas.domain.repository.CardRepository

class DeleteCardUseCase(private val repository: CardRepository) {
    suspend operator fun invoke(cardId: String): Result<Boolean> {
        return repository.deleteCardFromCollection(cardId)
    }
}