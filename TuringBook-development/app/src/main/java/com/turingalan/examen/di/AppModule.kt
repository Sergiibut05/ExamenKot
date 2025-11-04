package com.turingalan.examen.di


import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class AppModule {
    // TODO Inyectar dependecias necesarias en la aplicación
}