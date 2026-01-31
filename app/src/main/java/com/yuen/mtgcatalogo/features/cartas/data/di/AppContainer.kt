package com.yuen.mtgcatalogo.features.cartas.data.di

import com.yuen.mtgcatalogo.core.network.RetrofitClient
import com.yuen.mtgcatalogo.features.cartas.data.datasource.remote.MtgApiService
import com.yuen.mtgcatalogo.features.cartas.data.repository.CardRepositoryImpl
import com.yuen.mtgcatalogo.features.cartas.domain.repository.CardRepository
import com.yuen.mtgcatalogo.features.cartas.domain.usecase.*

object AppContainer {

    private val apiService: MtgApiService by lazy {
        RetrofitClient.instance.create(MtgApiService::class.java)
    }

    val repository: CardRepository by lazy {
        CardRepositoryImpl(apiService)
    }

    val getCardsUseCase: GetCardsUseCase by lazy {
        GetCardsUseCase(repository)
    }

    val getCardDetailUseCase: GetCardDetailUseCase by lazy {
        GetCardDetailUseCase(repository)
    }

    val saveCardUseCase: SaveCardUseCase by lazy {
        SaveCardUseCase(repository)
    }

    val updateCardNotesUseCase: UpdateCardNotesUseCase by lazy {
        UpdateCardNotesUseCase(repository)
    }

    val deleteCardUseCase: DeleteCardUseCase by lazy {
        DeleteCardUseCase(repository)
    }
}