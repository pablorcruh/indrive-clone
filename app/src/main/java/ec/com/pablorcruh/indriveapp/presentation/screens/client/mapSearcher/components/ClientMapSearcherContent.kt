package ec.com.pablorcruh.indriveapp.presentation.screens.client.mapSearcher.components

import android.util.Log
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.BottomSheetScaffold
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.rememberBottomSheetScaffoldState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MapStyleOptions
import com.google.android.libraries.places.api.model.Place
import com.google.maps.android.compose.CameraMoveStartedReason
import com.google.maps.android.compose.CameraPositionState
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.MapProperties
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.MarkerState
import com.google.maps.android.compose.rememberCameraPositionState
import ec.com.pablorcruh.indriveapp.R
import ec.com.pablorcruh.indriveapp.presentation.components.DefaultTextField
import ec.com.pablorcruh.indriveapp.presentation.screens.client.mapSearcher.ClientMapSearcherViewModel
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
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

    var showSearchModal by remember {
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

    BottomSheetScaffold(
        sheetContent = {
            AnimatedVisibility(visible = !viewModel.isInteractingWithMap){
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(calculateSheetHeight(viewModel))
                        .background(Color.White)
                ) {
                    Card(
                        modifier = Modifier
                            .clickable{
                                showSearchModal = true
                            },
                        elevation = CardDefaults.cardElevation(
                            defaultElevation = 6.dp
                        ),
                        colors = CardDefaults.cardColors(
                            containerColor = Color.Gray
                        )
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxSize()
                                .height(50.dp)
                        ){
                            Icon(
                                imageVector = Icons.Default.Search,
                                contentDescription = null
                            )
                            Text(
                                text = query
                            )
                        }
                    }
                }
            }
        },
        scaffoldState = rememberBottomSheetScaffoldState(),
        sheetPeekHeight = calculateSheetHeight(viewModel),
        content = {
            Box(
                modifier = Modifier.fillMaxSize()
            ){
                GoogleMap(
                    modifier = Modifier
                        .fillMaxHeight(
                            fraction = if(viewModel.isInteractingWithMap) 0.95f else 0.6f
                        )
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
                checkForMapInteraction(
                    cameraPositionState,
                    viewModel
                )
                if(showSearchModal){
                    PlaceSearchModal(
                        onDismissRequest = {
                            showSearchModal = false
                        },
                        onPlaceSelected = { place ->
                            query = place .address ?: ""
                            showSearchModal = false
                        },
                        viewModel = viewModel
                    )
                }
            }
        }
    )
}

@Composable
private fun PlaceSearchModal(
    onDismissRequest: () -> Unit,
    onPlaceSelected: (place: Place) -> Unit,
    viewModel: ClientMapSearcherViewModel
    ){

    val placePredictions by viewModel.placePredictions.collectAsState()
    var searchQuery by remember {
        mutableStateOf("")
    }
    val searchQueryState = remember {
        mutableStateOf("")
    }

    Dialog(
        onDismissRequest =  onDismissRequest,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .fillMaxWidth(fraction = 0.9f)
                .background(Color.White)
        ){
            Column(
                modifier = Modifier.fillMaxSize()
            ){
                DefaultTextField(
                    modifier = Modifier,
                    value = searchQuery,
                    label = "Recoger en:",
                    icon = Icons.Default.LocationOn,
                    onValueChange = {
                        searchQuery = it
                        searchQueryState.value = it
                    }
                )
                LazyColumn{
                    items(placePredictions){prediction ->
                        Text(
                            text = prediction.fullText,
                            modifier = Modifier
                                .fillMaxSize()
                                .clickable{
                                    viewModel.getPlaceDetails(prediction.placeId){place ->
                                        onPlaceSelected(place)
                                    }
                                }
                        )
                    }
                }
            }
        }
    }
    LaunchedEffect(searchQueryState.value) {
        if(searchQueryState.value.isNotEmpty()){
            delay(500)
            if(searchQueryState.value == searchQuery){
                viewModel.getPlacePredictions(searchQueryState.value)
            }
        }
    }
}

@Composable
private fun calculateSheetHeight(viewModel: ClientMapSearcherViewModel): Dp{
    val normalHeight = LocalConfiguration.current.screenHeightDp.dp * 0.4f
    val minimizedHeight = 50.dp
    return animateDpAsState(
        if(viewModel.isInteractingWithMap) minimizedHeight else normalHeight,
        animationSpec = spring(stiffness = 300f)
    ).value
}


@Composable
private fun checkForMapInteraction(
    cameraPositionState: CameraPositionState,
    viewModel: ClientMapSearcherViewModel
){

    var initialCameraPosition by remember {
        mutableStateOf(cameraPositionState.position)
    }

    val onCameraMoveStart: (cameraPosition: CameraPosition) -> Unit = { newPosition ->
        initialCameraPosition = newPosition
        viewModel.isInteractingWithMap = true
    }

    val onMapCameraIdle: (cameraPosition: CameraPosition) -> Unit = { newCameraPosition ->
        val cameraMovementReason = cameraPositionState.cameraMoveStartedReason
        if(newCameraPosition.zoom < initialCameraPosition.zoom) viewModel.isInteractingWithMap = false
        if(newCameraPosition.zoom > initialCameraPosition.zoom) viewModel.isInteractingWithMap = false
        if(newCameraPosition.bearing != initialCameraPosition.bearing) viewModel.isInteractingWithMap = false

        if(cameraMovementReason == CameraMoveStartedReason.GESTURE){
            if(newCameraPosition.target != initialCameraPosition.target){
                viewModel.isInteractingWithMap = false
            }
        }
        initialCameraPosition = newCameraPosition
    }

    LaunchedEffect(cameraPositionState.isMoving) {
        if(cameraPositionState.isMoving){
            onCameraMoveStart(cameraPositionState.position)
        }else{
            onMapCameraIdle(cameraPositionState.position)
        }
    }


}