package com.yuen.mtgcatalogo.features.cartas.domain.usecase

import com.yuen.mtgcatalogo.features.cartas.domain.entities.Card
import com.yuen.mtgcatalogo.features.cartas.domain.repository.CardRepository

class GetCardDetailUseCase(private val repository: CardRepository) {
    suspend operator fun invoke(id: String): Result<Card> {
        return repository.getCardById(id)
    }
}