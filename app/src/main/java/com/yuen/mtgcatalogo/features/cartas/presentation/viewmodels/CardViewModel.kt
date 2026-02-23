package com.yuen.mtgcatalogo.features.cartas.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yuen.mtgcatalogo.features.cartas.domain.entities.Card
import com.yuen.mtgcatalogo.features.cartas.domain.usecase.*
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class CardsUiState(
    val cards: List<Card> = emptyList(),
    val myCollection: List<Card> = emptyList(),
    val selectedCard: Card? = null,
    val isLoading: Boolean = false,
    val error: String? = null,
    val searchQuery: String = "",
    val successMessage: String? = null
)

@HiltViewModel
class CardViewModel @Inject constructor(
    private val getCardsUseCase: GetCardsUseCase,
    private val getCardDetailUseCase: GetCardDetailUseCase,
    private val saveCardUseCase: SaveCardUseCase,
    private val updateCardNotesUseCase: UpdateCardNotesUseCase,
    private val deleteCardUseCase: DeleteCardUseCase,
    private val getMyCollectionUseCase: GetMyCollectionUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(CardsUiState())
    val uiState: StateFlow<CardsUiState> = _uiState.asStateFlow()

    fun searchCards(query: String) {
        if (query.isBlank()) return
        _uiState.value = _uiState.value.copy(
            isLoading = true, error = null, searchQuery = query
        )
        viewModelScope.launch {
            getCardsUseCase(query)
                .onSuccess { cards ->
                    _uiState.value = _uiState.value.copy(
                        cards = cards, isLoading = false
                    )
                }
                .onFailure { e ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false, error = e.message
                    )
                }
        }
    }

    fun selectCard(card: Card) {
        _uiState.value = _uiState.value.copy(selectedCard = card)
    }

    fun saveToCollection(card: Card) {
        viewModelScope.launch {
            saveCardUseCase(card)
                .onSuccess {
                    _uiState.value = _uiState.value.copy(
                        successMessage = "${card.name} agregada a tu colección"
                    )
                    loadMyCollection()
                }
                .onFailure { e ->
                    _uiState.value = _uiState.value.copy(error = e.message)
                }
        }
    }

    fun updateNotes(cardId: String, notes: String) {
        viewModelScope.launch {
            updateCardNotesUseCase(cardId, notes)
                .onSuccess {
                    _uiState.value = _uiState.value.copy(
                        successMessage = "Notas actualizadas"
                    )
                    loadMyCollection()
                }
                .onFailure { e ->
                    _uiState.value = _uiState.value.copy(error = e.message)
                }
        }
    }

    fun deleteFromCollection(cardId: String) {
        viewModelScope.launch {
            deleteCardUseCase(cardId)
                .onSuccess {
                    _uiState.value = _uiState.value.copy(
                        successMessage = "Carta eliminada de tu colección"
                    )
                    loadMyCollection()
                }
                .onFailure { e ->
                    _uiState.value = _uiState.value.copy(error = e.message)
                }
        }
    }

    fun loadMyCollection() {
        viewModelScope.launch {
            getMyCollectionUseCase()
                .onSuccess { collection ->
                    _uiState.value = _uiState.value.copy(myCollection = collection)
                }
        }
    }

    fun clearMessage() {
        _uiState.value = _uiState.value.copy(successMessage = null, error = null)
    }
}