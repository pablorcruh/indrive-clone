package ec.com.pablorcruh.indriveapp.domain.usecases.location

import com.google.android.gms.maps.model.LatLng
import ec.com.pablorcruh.indriveapp.domain.repository.LocationRepository

class GetPlaceFromLatLng(
    private val locationRepository: LocationRepository) {

    suspend operator fun invoke(latLng: LatLng) = locationRepository.getPlaceFromLatLng(latLng)
}