package ec.com.pablorcruh.indriveapp.domain.usecases.location

import com.google.android.gms.maps.model.LatLng
import ec.com.pablorcruh.indriveapp.domain.repository.LocationRepository

class GetRouteUseCase(
    private val locationRepository: LocationRepository
) {

    suspend operator fun invoke(origin: LatLng, destination: LatLng) = locationRepository.getRoute(origin, destination)
}