package ec.com.pablorcruh.indriveapp.presentation.screens.client.mapSearcher.components

import android.util.Log
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MapStyleOptions
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.MapProperties
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.MarkerState
import com.google.maps.android.compose.rememberCameraPositionState
import ec.com.pablorcruh.indriveapp.R
import ec.com.pablorcruh.indriveapp.presentation.components.DefaultTextField
import ec.com.pablorcruh.indriveapp.presentation.screens.client.mapSearcher.ClientMapSearcherViewModel

@Composable
fun ClientMapSearcherContent(
    navHostController: NavHostController,
    paddingValues: PaddingValues,
    viewModel: ClientMapSearcherViewModel = hiltViewModel()
){
    var query by remember{
        mutableStateOf("")
    }
    val placePredictions by viewModel.placePredictions.collectAsState()
    val selectedPlace by viewModel.selectedPlace.collectAsState()
    val context = LocalContext.current
    val location by viewModel.location.collectAsState()
    val cameraPositionState = rememberCameraPositionState()
    var isCameraCentered by remember{
        mutableStateOf(false)
    }

    val mapProperties by remember{
        mutableStateOf(
            MapProperties(
                mapStyleOptions = MapStyleOptions.loadRawResourceStyle(context, R.raw.map_style),
                isMyLocationEnabled = true,
            )
        )
    }

    LaunchedEffect(location) {
        if(location != null && !isCameraCentered){
            cameraPositionState.position = CameraPosition.fromLatLngZoom(location!!, 14f)
            isCameraCentered = true
        }
    }

    Box{
        GoogleMap(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            cameraPositionState = cameraPositionState,
            properties = mapProperties
        ){
            location.let{position ->
                Log.d("ClientMapSearcherContent", "Position: ${position}")
                if(position !=null){
                    Marker(
                        state = MarkerState(position = position)
                    )
                }
            }
        }
        Column {
            DefaultTextField(
                modifier = Modifier,
                value = query,
                label = "Recoger en:",
                icon = Icons.Default.LocationOn,
                onValueChange = {
                    query = it
                    viewModel.getPlacePredictions(query)
                }
            )
            LazyColumn{
                items(placePredictions){prediction ->
                    Text(
                        text = prediction.fullText,
                        modifier = Modifier
                            .fillMaxSize()
                            .clickable{
                                viewModel.getPlaceDetails(prediction.placeId)
                            }
                    )
                }
            }
            selectedPlace?.let{place ->
                Text(text = "${place.name} ${place.latLng}")
            }
        }
    }
}