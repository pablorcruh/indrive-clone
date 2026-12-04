package ec.com.pablorcruh.indriveapp.presentation.screens.client.mapSearcher

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.android.gms.maps.model.LatLng
import dagger.hilt.android.lifecycle.HiltViewModel
import ec.com.pablorcruh.indriveapp.domain.usecases.location.LocationUsesCases
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ClientMapSearcherViewModel @Inject constructor(
    private val locationUsesCases: LocationUsesCases
): ViewModel() {

    val location = mutableStateOf<LatLng?>(null)

    fun startLocationUpdates() = viewModelScope.launch {
        locationUsesCases.getLocationUpdate{position ->
            location.value = position
        }
    }
}