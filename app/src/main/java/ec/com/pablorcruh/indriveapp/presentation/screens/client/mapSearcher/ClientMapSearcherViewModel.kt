package ec.com.pablorcruh.indriveapp.presentation.screens.client.mapSearcher

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.android.gms.maps.model.LatLng
import dagger.hilt.android.lifecycle.HiltViewModel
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

    fun startLocationUpdates() = viewModelScope.launch {
        locationUsesCases.getLocationUpdate{position ->
            _location.value = position
        }
    }
}