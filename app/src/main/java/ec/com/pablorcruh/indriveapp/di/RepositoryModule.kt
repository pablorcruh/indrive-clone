package ec.com.pablorcruh.indriveapp.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import ec.com.pablorcruh.indriveapp.data.datasource.local.datastore.LocalDatastore
import ec.com.pablorcruh.indriveapp.data.datasource.remote.service.AuthService
import ec.com.pablorcruh.indriveapp.data.repository.AuthRepositoryImpl
import ec.com.pablorcruh.indriveapp.domain.repository.AuthRepository

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides
    fun providesAuthRepository(authService: AuthService, localDataStore: LocalDatastore): AuthRepository{
        return AuthRepositoryImpl(authService, localDataStore)
    }
}