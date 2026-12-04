package ec.com.pablorcruh.indriveapp.domain.repository

import com.google.android.gms.maps.model.LatLng

interface LocationRepository {

    fun getLocationUpdates(callback: (position: LatLng) -> Unit)
}