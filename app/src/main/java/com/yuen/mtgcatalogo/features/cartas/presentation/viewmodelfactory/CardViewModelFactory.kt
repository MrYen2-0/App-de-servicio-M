package com.yuen.mtgcatalogo.features.cartas.presentation.viewmodelfactory

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.yuen.mtgcatalogo.features.cartas.data.di.AppContainer
import com.yuen.mtgcatalogo.features.cartas.presentation.viewmodels.CardViewModel

class CardViewModelFactory : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(CardViewModel::class.java)) {
            return CardViewModel(
                getCardsUseCase = AppContainer.getCardsUseCase,
                getCardDetailUseCase = AppContainer.getCardDetailUseCase,
                saveCardUseCase = AppContainer.saveCardUseCase,
                updateCardNotesUseCase = AppContainer.updateCardNotesUseCase,
                deleteCardUseCase = AppContainer.deleteCardUseCase
            ) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}