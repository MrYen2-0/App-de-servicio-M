package com.yuen.mtgcatalogo.features.cartas.data.repository

import com.yuen.mtgcatalogo.features.cartas.data.datasource.remote.MtgApiService
import com.yuen.mtgcatalogo.features.cartas.data.mapper.CardMapper
import com.yuen.mtgcatalogo.features.cartas.domain.entities.Card
import com.yuen.mtgcatalogo.features.cartas.domain.repository.CardRepository
import javax.inject.Inject

class CardRepositoryImpl @Inject constructor(
    private val apiService: MtgApiService
) : CardRepository {

    // Colección local en memoria (simula la base de datos)
    private val myCollection = mutableListOf<Card>()

    override suspend fun searchCards(query: String): Result<List<Card>> {
        return try {
            val response = apiService.searchCards(query)
            if (response.isSuccessful) {
                val cards = response.body()?.cards ?: emptyList()
                Result.success(CardMapper.fromDtoList(cards))
            } else {
                Result.failure(Exception("Error: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getCardById(id: String): Result<Card> {
        return try {
            val response = apiService.getCardById(id)
            if (response.isSuccessful) {
                val cardDto = response.body()?.get("card")
                if (cardDto != null) {
                    Result.success(CardMapper.fromDto(cardDto))
                } else {
                    Result.failure(Exception("Carta no encontrada"))
                }
            } else {
                Result.failure(Exception("Error: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    // POST — Guardar carta en mi colección
    override suspend fun saveCardToCollection(card: Card): Result<Card> {
        return try {
            // Intentar POST en la API (demostrativo)
            try {
                apiService.addCard(CardMapper.toDto(card))
            } catch (_: Exception) { /* API de solo lectura, se espera error */ }

            // Guardar localmente
            if (myCollection.none { it.id == card.id }) {
                myCollection.add(card)
            }
            Result.success(card)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    // PUT — Actualizar notas de una carta
    override suspend fun updateCardNotes(cardId: String, notes: String): Result<Card> {
        return try {
            val index = myCollection.indexOfFirst { it.id == cardId }
            if (index != -1) {
                val updated = myCollection[index].copy(notes = notes)

                // Intentar PUT en la API (demostrativo)
                try {
                    apiService.updateCard(cardId, CardMapper.toDto(updated))
                } catch (_: Exception) { /* API de solo lectura */ }

                myCollection[index] = updated
                Result.success(updated)
            } else {
                Result.failure(Exception("Carta no encontrada en colección"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    // DELETE — Eliminar carta de mi colección
    override suspend fun deleteCardFromCollection(cardId: String): Result<Boolean> {
        return try {
            // Intentar DELETE en la API (demostrativo)
            try {
                apiService.deleteCard(cardId)
            } catch (_: Exception) { /* API de solo lectura */ }

            val removed = myCollection.removeAll { it.id == cardId }
            Result.success(removed)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getMyCollection(): Result<List<Card>> {
        return Result.success(myCollection.toList())
    }
}