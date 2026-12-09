package ec.com.pablorcruh.indriveapp.domain.model

import com.google.gson.annotations.SerializedName
data class Route(
    val duration: String?,
    val distanceMeters: Int?,
    val polyline: PolylineDto
)

data class PolylineDto(
    val encodedPolyline: String
)

data class ComputeRoutesResponse(
    val routes: List<Route>
)

data class ComputeRoutesRequest(
    val origin: Waypoint,
    val destination: Waypoint,
    val travelMode: String = "DRIVE",   // DRIVE, WALK, BICYCLE, TRANSIT, TWO_WHEELER
    val routingPreference: String? = "TRAFFIC_AWARE", // must be null for WALK, BICYCLE, TRANSIT
    val languageCode: String = "en-US",
    val units: String = "METRIC"
)

data class Waypoint(val location: LocationDto)
data class LocationDto(val latLng: LatLngDto)
data class LatLngDto(val latitude: Double, val longitude: Double)
