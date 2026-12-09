package ec.com.pablorcruh.indriveapp.domain.usecases.location

data class LocationUsesCases(
    val getLocationUpdate: GetLocationUpdatesUseCase,
    val getPlacePrediction: GetPlacePredictionUseCase,
    val getPlaceDetails: GetPlaceDetailsUseCase,
    val getPlaceFromLatLng: GetPlaceFromLatLng,
    val getRoute: GetRouteUseCase
)
