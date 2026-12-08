package ec.com.pablorcruh.indriveapp.presentation.screens.client.mapSearcher

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.android.gms.maps.model.LatLng
import com.google.android.libraries.places.api.model.Place
import dagger.hilt.android.lifecycle.HiltViewModel
import ec.com.pablorcruh.indriveapp.domain.model.PlacePrediction
import ec.com.pablorcruh.indriveapp.domain.usecases.location.LocationUsesCases
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ClientMapSearcherViewModel @Inject constructor(
    private val locationUsesCases: LocationUsesCases
): ViewModel() {

    private val _location = MutableStateFlow<LatLng?>(null)
    val location: StateFlow<LatLng?> get() = _location

    private val _placePredictions = MutableStateFlow<List<PlacePrediction>>(emptyList())
    val placePredictions : StateFlow<List<PlacePrediction>> get() = _placePredictions

    private val _selectedPlace = MutableStateFlow<Place?>(null)
    val selectedPlace: StateFlow<Place?> get() = _selectedPlace

    var isInteractingWithMap by mutableStateOf(false)

    fun startLocationUpdates() = viewModelScope.launch {
        locationUsesCases.getLocationUpdate{position ->
            _location.value = position
        }
    }

    fun getPlacePredictions(query: String) = viewModelScope.launch {
        _placePredictions.value = locationUsesCases.getPlacePrediction(query)
    }

    fun getPlaceDetails(placeId: String, onPlaceSelected: (place: Place) -> Unit) = viewModelScope.launch {
        val place = locationUsesCases.getPlaceDetails(placeId)
        _selectedPlace.value = place
        onPlaceSelected(place)

    }
}