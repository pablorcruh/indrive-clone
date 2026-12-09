package ec.com.pablorcruh.indriveapp.domain.repository

import com.google.android.gms.maps.model.LatLng
import com.google.android.libraries.places.api.model.Place
import ec.com.pablorcruh.indriveapp.domain.model.PlacePrediction

interface LocationRepository {

    fun getLocationUpdates(callback: (position: LatLng) -> Unit)

    suspend fun getPlacePrediction(query: String): List<PlacePrediction>

    suspend fun getPlaceDetails(placeId: String): Place

    suspend fun getPlaceFromLatLng(latLng: LatLng): Place?

    suspend fun getRoute(origin: LatLng, destination: LatLng): List<LatLng>?

}