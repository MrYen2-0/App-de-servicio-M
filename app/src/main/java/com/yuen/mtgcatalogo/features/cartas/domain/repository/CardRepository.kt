package com.yuen.mtgcatalogo.features.cartas.domain.repository

import com.yuen.mtgcatalogo.features.cartas.domain.entities.Card

interface CardRepository {
    suspend fun searchCards(query: String): Result<List<Card>>
    suspend fun getCardById(id: String): Result<Card>
    suspend fun saveCardToCollection(card: Card): Result<Card>
    suspend fun updateCardNotes(cardId: String, notes: String): Result<Card>
    suspend fun deleteCardFromCollection(cardId: String): Result<Boolean>
    suspend fun getMyCollection(): Result<List<Card>>
}