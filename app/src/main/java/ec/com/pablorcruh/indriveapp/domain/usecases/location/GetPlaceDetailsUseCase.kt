package ec.com.pablorcruh.indriveapp.domain.usecases.location

import ec.com.pablorcruh.indriveapp.domain.repository.LocationRepository

class GetPlaceDetailsUseCase(
    private val locationRepository: LocationRepository
) {

    suspend operator fun invoke(placeId: String) = locationRepository.getPlaceDetails(placeId)
}