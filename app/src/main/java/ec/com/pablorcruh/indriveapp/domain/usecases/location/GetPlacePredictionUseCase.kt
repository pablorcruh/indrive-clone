package ec.com.pablorcruh.indriveapp.domain.usecases.location

import ec.com.pablorcruh.indriveapp.domain.repository.LocationRepository

class GetPlacePredictionUseCase(
    private val locationRepository: LocationRepository
) {
    suspend operator fun invoke(query: String) = locationRepository.getPlacePrediction(query)
}