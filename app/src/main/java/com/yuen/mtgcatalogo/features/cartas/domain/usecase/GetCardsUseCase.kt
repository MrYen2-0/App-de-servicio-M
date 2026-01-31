package com.yuen.mtgcatalogo.features.cartas.domain.usecase

import com.yuen.mtgcatalogo.features.cartas.domain.entities.Card
import com.yuen.mtgcatalogo.features.cartas.domain.repository.CardRepository

class GetCardsUseCase(private val repository: CardRepository) {
    suspend operator fun invoke(query: String): Result<List<Card>> {
        return repository.searchCards(query)
    }
}