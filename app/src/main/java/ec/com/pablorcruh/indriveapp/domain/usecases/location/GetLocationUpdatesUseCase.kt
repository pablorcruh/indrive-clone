package ec.com.pablorcruh.indriveapp.domain.usecases.location

import com.google.android.gms.maps.model.LatLng
import ec.com.pablorcruh.indriveapp.domain.repository.LocationRepository

class GetLocationUpdatesUseCase(
    private val locationRepository: LocationRepository
) {
    operator fun invoke(callback: (position: LatLng)-> Unit) = locationRepository.getLocationUpdates(callback)
}