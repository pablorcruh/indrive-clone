package ec.com.pablorcruh.indriveapp.data.repository

import com.google.android.gms.maps.model.LatLng
import ec.com.pablorcruh.indriveapp.data.datasource.local.location.LocationDataSource
import ec.com.pablorcruh.indriveapp.domain.repository.LocationRepository

class LocationRepositoryImpl(
    private val locationDatasource: LocationDataSource
): LocationRepository {
    override fun getLocationUpdates(callback: (position: LatLng) -> Unit) {
        locationDatasource.getLocationUpdates(callback)
    }
}