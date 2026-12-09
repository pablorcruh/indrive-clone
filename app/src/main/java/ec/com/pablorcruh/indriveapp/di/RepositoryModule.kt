package ec.com.pablorcruh.indriveapp.di

import android.location.Geocoder
import com.google.android.libraries.places.api.net.PlacesClient
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import ec.com.pablorcruh.indriveapp.data.datasource.local.datastore.LocalDatastore
import ec.com.pablorcruh.indriveapp.data.datasource.local.location.LocationDataSource
import ec.com.pablorcruh.indriveapp.data.datasource.remote.service.AuthService
import ec.com.pablorcruh.indriveapp.data.datasource.remote.service.GoogleMapsService
import ec.com.pablorcruh.indriveapp.data.datasource.remote.service.UserService
import ec.com.pablorcruh.indriveapp.data.repository.AuthRepositoryImpl
import ec.com.pablorcruh.indriveapp.data.repository.LocationRepositoryImpl
import ec.com.pablorcruh.indriveapp.data.repository.UserRepositoryImpl
import ec.com.pablorcruh.indriveapp.domain.repository.AuthRepository
import ec.com.pablorcruh.indriveapp.domain.repository.LocationRepository
import ec.com.pablorcruh.indriveapp.domain.repository.UserRepository

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides
    fun providesAuthRepository(authService: AuthService, localDataStore: LocalDatastore): AuthRepository{
        return AuthRepositoryImpl(authService, localDataStore)
    }
    @Provides
    fun providesUserRepository(userService: UserService): UserRepository{
        return UserRepositoryImpl(userService)
    }

    @Provides
    fun providesLocationRepository(
        locationDataSource: LocationDataSource,
        placesClient: PlacesClient,
        geocoder: Geocoder,
        googleMapsService: GoogleMapsService
        ): LocationRepository{
        return LocationRepositoryImpl(locationDataSource, placesClient, geocoder, googleMapsService)
    }
}