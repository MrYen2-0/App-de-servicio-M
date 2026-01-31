package com.yuen.mtgcatalogo.features.cartas.data.datasource.remote

import com.yuen.mtgcatalogo.features.cartas.data.models.CardDto
import com.yuen.mtgcatalogo.features.cartas.data.models.CardsResponse
import retrofit2.Response
import retrofit2.http.*

interface MtgApiService {

    // GET - Buscar cartas por nombre
    @GET("cards")
    suspend fun searchCards(
        @Query("name") name: String,
        @Query("pageSize") pageSize: Int = 20
    ): Response<CardsResponse>

    // GET - Obtener carta por ID
    @GET("cards/{id}")
    suspend fun getCardById(
        @Path("id") id: String
    ): Response<Map<String, CardDto>>

    // POST - Simular agregar carta a colección
    // (La API de MTG es de solo lectura, este endpoint es demostrativo)
    @POST("cards")
    suspend fun addCard(
        @Body card: CardDto
    ): Response<CardDto>

    // PUT - Simular actualizar carta
    @PUT("cards/{id}")
    suspend fun updateCard(
        @Path("id") id: String,
        @Body card: CardDto
    ): Response<CardDto>

    // DELETE - Simular eliminar carta
    @DELETE("cards/{id}")
    suspend fun deleteCard(
        @Path("id") id: String
    ): Response<Unit>
}