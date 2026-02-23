package com.yuen.mtgcatalogo.features.cartas.domain.usecase

import com.yuen.mtgcatalogo.features.cartas.domain.entities.Card
import com.yuen.mtgcatalogo.features.cartas.domain.repository.CardRepository

class GetMyCollectionUseCase(private val repository: CardRepository) {
    suspend operator fun invoke(): Result<List<Card>> {
        return repository.getMyCollection()
    }
}
