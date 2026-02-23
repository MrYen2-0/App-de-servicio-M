package com.yuen.mtgcatalogo.di

import com.yuen.mtgcatalogo.features.cartas.domain.repository.CardRepository
import com.yuen.mtgcatalogo.features.cartas.domain.usecase.DeleteCardUseCase
import com.yuen.mtgcatalogo.features.cartas.domain.usecase.GetCardDetailUseCase
import com.yuen.mtgcatalogo.features.cartas.domain.usecase.GetCardsUseCase
import com.yuen.mtgcatalogo.features.cartas.domain.usecase.GetMyCollectionUseCase
import com.yuen.mtgcatalogo.features.cartas.domain.usecase.SaveCardUseCase
import com.yuen.mtgcatalogo.features.cartas.domain.usecase.UpdateCardNotesUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object DomainModule {

    @Provides
    fun provideGetCardsUseCase(repository: CardRepository): GetCardsUseCase {
        return GetCardsUseCase(repository)
    }

    @Provides
    fun provideGetCardDetailUseCase(repository: CardRepository): GetCardDetailUseCase {
        return GetCardDetailUseCase(repository)
    }

    @Provides
    fun provideSaveCardUseCase(repository: CardRepository): SaveCardUseCase {
        return SaveCardUseCase(repository)
    }

    @Provides
    fun provideUpdateCardNotesUseCase(repository: CardRepository): UpdateCardNotesUseCase {
        return UpdateCardNotesUseCase(repository)
    }

    @Provides
    fun provideDeleteCardUseCase(repository: CardRepository): DeleteCardUseCase {
        return DeleteCardUseCase(repository)
    }

    @Provides
    fun provideGetMyCollectionUseCase(repository: CardRepository): GetMyCollectionUseCase {
        return GetMyCollectionUseCase(repository)
    }
}
