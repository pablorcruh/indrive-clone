package ec.com.pablorcruh.indriveapp.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import ec.com.pablorcruh.indriveapp.domain.repository.AuthRepository
import ec.com.pablorcruh.indriveapp.domain.usecases.auth.AuthUseCases
import ec.com.pablorcruh.indriveapp.domain.usecases.auth.LoginUseCase
import ec.com.pablorcruh.indriveapp.domain.usecases.auth.RegisterUseCase

@Module
@InstallIn(SingletonComponent::class)
object UseCaseModule {

    @Provides
    fun provideAuthUseCases(
        authRepository: AuthRepository
    ) = AuthUseCases(
        login = LoginUseCase(authRepository),
        register = RegisterUseCase(authRepository)
    )
}