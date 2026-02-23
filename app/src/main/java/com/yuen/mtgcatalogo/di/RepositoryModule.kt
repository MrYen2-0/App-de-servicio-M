package com.yuen.mtgcatalogo.di

import com.yuen.mtgcatalogo.features.cartas.data.repository.CardRepositoryImpl
import com.yuen.mtgcatalogo.features.cartas.domain.repository.CardRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    abstract fun bindCardRepository(impl: CardRepositoryImpl): CardRepository
}
