package ec.com.pablorcruh.indriveapp.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import ec.com.pablorcruh.indriveapp.domain.repository.AuthRepository
import ec.com.pablorcruh.indriveapp.domain.repository.LocationRepository
import ec.com.pablorcruh.indriveapp.domain.repository.UserRepository
import ec.com.pablorcruh.indriveapp.domain.usecases.auth.AuthUseCases
import ec.com.pablorcruh.indriveapp.domain.usecases.auth.GetSessionUseCase
import ec.com.pablorcruh.indriveapp.domain.usecases.auth.LoginUseCase
import ec.com.pablorcruh.indriveapp.domain.usecases.auth.LogoutUseCase
import ec.com.pablorcruh.indriveapp.domain.usecases.auth.RegisterUseCase
import ec.com.pablorcruh.indriveapp.domain.usecases.auth.SaveSessionUseCase
import ec.com.pablorcruh.indriveapp.domain.usecases.auth.UpdateSessionUseCase
import ec.com.pablorcruh.indriveapp.domain.usecases.location.GetLocationUpdatesUseCase
import ec.com.pablorcruh.indriveapp.domain.usecases.location.GetPlaceDetailsUseCase
import ec.com.pablorcruh.indriveapp.domain.usecases.location.GetPlaceFromLatLng
import ec.com.pablorcruh.indriveapp.domain.usecases.location.GetPlacePredictionUseCase
import ec.com.pablorcruh.indriveapp.domain.usecases.location.GetRouteUseCase
import ec.com.pablorcruh.indriveapp.domain.usecases.location.LocationUsesCases
import ec.com.pablorcruh.indriveapp.domain.usecases.user.UserUpdateUseCase
import ec.com.pablorcruh.indriveapp.domain.usecases.user.UserUseCases

@Module
@InstallIn(SingletonComponent::class)
object UseCaseModule {

    @Provides
    fun provideAuthUseCases(
        authRepository: AuthRepository
    ) = AuthUseCases(
        login = LoginUseCase(authRepository),
        register = RegisterUseCase(authRepository),
        saveSession = SaveSessionUseCase(authRepository),
        getSession = GetSessionUseCase(authRepository),
        logout = LogoutUseCase(authRepository),
        updateSession = UpdateSessionUseCase(authRepository)
    )

    @Provides
    fun providesUserUseCases(
        userRepository: UserRepository
    ) = UserUseCases(
        update = UserUpdateUseCase(userRepository)
    )

    @Provides
    fun providesLocationUseCases(locationRepository: LocationRepository) = LocationUsesCases(
        getLocationUpdate = GetLocationUpdatesUseCase(locationRepository),
        getPlacePrediction = GetPlacePredictionUseCase(locationRepository),
        getPlaceDetails = GetPlaceDetailsUseCase(locationRepository),
        getPlaceFromLatLng = GetPlaceFromLatLng(locationRepository),
        getRoute = GetRouteUseCase(locationRepository)
    )
}