package ec.com.pablorcruh.indriveapp.presentation.screens.client.mapSearcher.components

import android.util.Log
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.MapProperties
import com.google.maps.android.compose.rememberCameraPositionState
import ec.com.pablorcruh.indriveapp.presentation.screens.client.mapSearcher.ClientMapSearcherViewModel

@Composable
fun ClientMapSearcherContent(
    navHostController: NavHostController,
    paddingValues: PaddingValues,
    viewModel: ClientMapSearcherViewModel = hiltViewModel()
){

    viewModel.location.let{position ->
        Log.d("ClientMapSearcherContent", "Position: ${position}")

    }

    val cameraPosition = rememberCameraPositionState{
        position = CameraPosition.fromLatLngZoom(LatLng(4.710451, -74.074522), 10f)
    }
    GoogleMap(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues),
        cameraPositionState = cameraPosition,
        properties = MapProperties(isMyLocationEnabled = true)
    )
}