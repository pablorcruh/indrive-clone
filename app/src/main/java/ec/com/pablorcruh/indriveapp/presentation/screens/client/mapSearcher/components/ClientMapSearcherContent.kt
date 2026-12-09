package ec.com.pablorcruh.indriveapp.presentation.screens.client.mapSearcher.components

import android.annotation.SuppressLint
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Money
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.BottomSheetScaffold
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.rememberBottomSheetScaffoldState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.google.android.gms.maps.MapsInitializer
import com.google.android.gms.maps.model.BitmapDescriptor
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
import com.google.maps.android.compose.Polyline
import com.google.maps.android.compose.rememberCameraPositionState
import ec.com.pablorcruh.indriveapp.R
import ec.com.pablorcruh.indriveapp.presentation.components.DefaultButton
import ec.com.pablorcruh.indriveapp.presentation.components.DefaultTextField
import ec.com.pablorcruh.indriveapp.presentation.screens.client.mapSearcher.ClientMapSearcherViewModel
import ec.com.pablorcruh.indriveapp.presentation.util.BitmapDescriptorFromVector
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ClientMapSearcherContent(
    navHostController: NavHostController,
    paddingValues: PaddingValues,
    viewModel: ClientMapSearcherViewModel = hiltViewModel()
){
    var originQuery by remember{ mutableStateOf("") }
    var destinationQuery by remember{ mutableStateOf("") }
    var priceQuery by remember{ mutableStateOf("") }
    val context = LocalContext.current
    val location by viewModel.location.collectAsState()
    val cameraPositionState = rememberCameraPositionState()
    var isCameraCentered by remember{ mutableStateOf(false) }
    var showSearchModal by remember { mutableStateOf(false) }
    var showPriceModal by remember { mutableStateOf(false) }
    var isOriginFocused by remember { mutableStateOf(false) }
    val originPlace by viewModel.originPlace.collectAsState()
    val destinationPlace by viewModel.destinationPlace.collectAsState()
    val route by viewModel.route.collectAsState()
    var isMapReady by remember {mutableStateOf(false)}

    var originMarkerDescriptor by remember{mutableStateOf<BitmapDescriptor?>(null)}
    var destinationMarkerDescriptor by remember { mutableStateOf<BitmapDescriptor?>(null)}
    var originMarkerPlace by remember {mutableStateOf<LatLng?>(null)}

    val mapProperties by remember{
        mutableStateOf(
            MapProperties(
                mapStyleOptions = MapStyleOptions.loadRawResourceStyle(context, R.raw.map_style),
                isMyLocationEnabled = true,
            )
        )
    }

    LaunchedEffect(isMapReady) {
        if (!isMapReady) return@LaunchedEffect
        MapsInitializer.initialize(context)
        originMarkerDescriptor = context.BitmapDescriptorFromVector(R.drawable.pin_map_128, 128,128)
        destinationMarkerDescriptor = context.BitmapDescriptorFromVector(R.drawable.flag_128, 128,128)
    }

    LaunchedEffect(route){
        if(route !=null){
            originMarkerPlace = originPlace?.latLng
        }
    }

    LaunchedEffect(originPlace) {
        originPlace?.let {place ->
            originQuery = place.address ?: ""
        }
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
                            .padding(
                                top = 15.dp,
                                start = 30.dp,
                                end = 30.dp
                            )
                            .clickable{
                                isOriginFocused = true
                                showSearchModal = true
                            },
                        elevation = CardDefaults.cardElevation(
                            defaultElevation = 2.dp
                        ),
                        colors = CardDefaults.cardColors(
                            containerColor = Color(0xFFEEEEEE)
                        )
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ){
                            Icon(
                                modifier = Modifier.size(30.dp).padding(start =5.dp),
                                imageVector = Icons.Outlined.Search,
                                contentDescription = null
                            )
                            Text(
                                modifier = Modifier.padding(start = 10.dp),
                                color = Color.Black,
                                text = originQuery.ifEmpty{"Recoger en:"}
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(10.dp) )
                    Card(
                        modifier = Modifier
                            .padding(
                                start = 30.dp,
                                end = 30.dp
                            )
                            .clickable{
                                isOriginFocused = false
                                showSearchModal = true
                            },
                        elevation = CardDefaults.cardElevation(
                            defaultElevation = 2.dp
                        ),
                        colors = CardDefaults.cardColors(
                            containerColor = Color(0xFFEEEEEE)
                        )
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ){
                            Icon(
                                modifier = Modifier.size(30.dp).padding(start = 5.dp),
                                imageVector = Icons.Outlined.LocationOn,
                                contentDescription = null
                            )
                            Text(
                                modifier = Modifier.padding(10.dp),
                                color = Color.Black,
                                text = destinationQuery.ifEmpty { "Destino" }
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(10.dp) )
                    Card(
                        modifier = Modifier
                            .padding(
                                start = 30.dp,
                                end = 30.dp
                            )
                            .clickable{
                                showPriceModal = true
                            },
                        elevation = CardDefaults.cardElevation(
                            defaultElevation = 2.dp
                        ),
                        colors = CardDefaults.cardColors(
                            containerColor = Color(0xFFEEEEEE)
                        )
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ){
                            Icon(
                                modifier = Modifier.size(30.dp).padding(start = 5.dp),
                                imageVector = Icons.Outlined.Info,
                                contentDescription = null
                            )
                            Text(
                                modifier = Modifier.padding(10.dp),
                                color = Color.Black,
                                text = priceQuery.ifEmpty { "Ofertar Precio" }
                            )
                        }
                    }
                    DefaultButton(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 30.dp, end = 30.dp, top = 20.dp),
                        text = "Buscar Conductor",
                        onClick = {}
                    )
                }
            }
        },
        scaffoldState = rememberBottomSheetScaffoldState(),
        sheetPeekHeight = calculateSheetHeight(viewModel),
        content = {
            Box(
                modifier = Modifier.fillMaxSize()
            ){
                Box(){
                    GoogleMap(
                        modifier = Modifier
                            .fillMaxHeight(
                                fraction = if(viewModel.isInteractingWithMap) 0.95f else 0.6f
                            )
                            .padding(paddingValues),
                        cameraPositionState = cameraPositionState,
                        properties = mapProperties,
                        onMapLoaded = {
                            isMapReady = true
                        }
                    ){
                        route?.let{routePoints ->
                            Polyline(
                                points = routePoints,
                                color = Color(0xFFFFE600),
                                width = 15f
                            )
                            if(originPlace?.latLng != null && destinationPlace?.latLng != null){
                                if(originMarkerPlace != null){
                                    Marker(
                                        icon = originMarkerDescriptor,
                                        state = MarkerState(position = originMarkerPlace!!)
                                    )
                                }
                                Marker(
                                    icon = destinationMarkerDescriptor,
                                    state = MarkerState(position = destinationPlace?.latLng!!)
                                )
                            }
                        }

                    }
                    if(originMarkerPlace == null){
                        Icon(
                            modifier = Modifier
                                .size(50.dp)
                                .align(alignment = Alignment.Center),
                            painter = painterResource(R.drawable.pin),
                            contentDescription = null,
                            tint = Color.Unspecified
                        )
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
                            if(isOriginFocused){
                                originQuery = place .address ?: ""
                                cameraPositionState.position = CameraPosition.fromLatLngZoom(place.latLng, 14f)
                            }else{
                                destinationQuery = place .address ?: ""
                            }
                            if(!originQuery.isNullOrBlank() && !destinationQuery.isNullOrBlank()){
                                viewModel.getRoute()
                            }
                            showSearchModal = false
                        },
                        isOriginFocused = isOriginFocused,
                        viewModel = viewModel
                    )
                }

                if(showPriceModal){
                    PriceModal(
                        onDismissRequest = {
                            showPriceModal = false
                        },
                        onPriceSelected = { price ->
                            priceQuery = price
                            showSearchModal = false
                        },
                    )
                }
            }
        }
    )
}

@SuppressLint("RememberInComposition")
@Composable
private fun PlaceSearchModal(
    onDismissRequest: () -> Unit,
    onPlaceSelected: (place: Place) -> Unit,
    isOriginFocused: Boolean,
    viewModel: ClientMapSearcherViewModel
    ){

    val placePredictions by viewModel.placePredictions.collectAsState()
    var originSearchQuery by remember { mutableStateOf("") }
    var destinationSearchQuery by remember { mutableStateOf("") }
    val searchQueryState = remember { mutableStateOf("") }
    val focusRequester = remember { FocusRequester() }
    val keyboardController = LocalSoftwareKeyboardController.current

    LaunchedEffect(isOriginFocused) {
        focusRequester.requestFocus()
        keyboardController?.show()
    }

    Dialog(
        onDismissRequest =  onDismissRequest,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .fillMaxWidth(fraction = 0.75f)
                .background(Color.White)
                .clip(
                    RoundedCornerShape(
                        topStart = 30.dp,
                        topEnd = 30.dp
                    )
                )
        ){
            Column(
                modifier = Modifier.fillMaxSize()
            ){
                Row(
                    modifier =
                        Modifier
                            .fillMaxWidth()
                            .height(55.dp)
                            .background(Color.Black),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ){
                    Text(
                        modifier = Modifier
                            .padding(30.dp),
                        text = "INTRODUCE TU RUTA",
                        fontSize = 20.sp,
                        color = Color.White
                    )
                    IconButton(
                        modifier = Modifier.padding(end=30.dp),
                        onClick = onDismissRequest,
                        colors = IconButtonDefaults.iconButtonColors(contentColor = Color.White)
                    ) {
                        Icon(imageVector = Icons.Default.Close, contentDescription = null)
                    }
                }
                DefaultTextField(
                    modifier = Modifier
                        .fillMaxWidth()
                        .focusRequester(
                            if(isOriginFocused) focusRequester else FocusRequester()
                        )
                        .padding(
                            top = 20.dp,
                            start = 30.dp,
                            end = 30.dp
                        ),
                    value = originSearchQuery,
                    label = "Recoger en:",
                    icon = Icons.Default.LocationOn,
                    onValueChange = {
                        originSearchQuery = it
                        if(isOriginFocused){
                            searchQueryState.value = it
                        }
                    },
                    enabled = isOriginFocused,
                    background = Color(0xFFEEEEEE)
                )
                DefaultTextField(
                    modifier = Modifier
                        .fillMaxWidth()
                        .focusRequester(
                            if(!isOriginFocused) focusRequester else FocusRequester()
                        )
                        .padding(
                            top = 20.dp,
                            start = 30.dp,
                            end = 30.dp
                        ),
                    value = destinationSearchQuery,
                    label = "Destino",
                    icon = Icons.Default.LocationOn,
                    onValueChange = {
                        destinationSearchQuery = it
                        if(!isOriginFocused){
                            searchQueryState.value = it
                        }
                    },
                    enabled = !isOriginFocused,
                    background = Color(0xFFEEEEEE)
                )
                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 30.dp, end=30.dp)
                ){
                    items(placePredictions){prediction ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ){
                            Text(
                                text = prediction.fullText,
                                fontSize = 17.sp,
                                color = Color.Black,
                                modifier = Modifier
                                    .fillMaxSize()
                                    .clickable{
                                        viewModel.getPlaceDetails(prediction.placeId, isOriginFocused){place ->
                                            onPlaceSelected(place)
                                            onDismissRequest()
                                        }
                                    }
                            )
                        }
                        HorizontalDivider(
                            modifier = Modifier.padding(top = 5.dp),
                            color =Color(0xFFEEEEEE))
                    }
                }
            }
        }
    }
    LaunchedEffect(searchQueryState.value) {
        if(searchQueryState.value.isNotEmpty()){
            delay(500)
            if(searchQueryState.value == if(isOriginFocused) originSearchQuery else destinationSearchQuery){
                viewModel.getPlacePredictions(searchQueryState.value)
            }
        }
    }
}

@SuppressLint("RememberInComposition")
@Composable
private fun PriceModal(
    onDismissRequest: () -> Unit,
    onPriceSelected: (price: String) -> Unit
){

    var priceQuery by remember { mutableStateOf("") }
    val focusRequester = remember { FocusRequester() }
    val keyboardController = LocalSoftwareKeyboardController.current

    LaunchedEffect(Unit) {
        focusRequester.requestFocus()
        keyboardController?.show()
    }

    Dialog(
        onDismissRequest =  onDismissRequest,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .fillMaxWidth(fraction = 0.75f)
                .background(Color.White)
                .clip(
                    RoundedCornerShape(
                        topStart = 30.dp,
                        topEnd = 30.dp
                    )
                )
        ){
            Column(
                modifier = Modifier.fillMaxSize()
            ){
                Row(
                    modifier =
                        Modifier
                            .fillMaxWidth()
                            .height(55.dp)
                            .background(Color.Black),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ){
                    Text(
                        modifier = Modifier
                            .padding(30.dp),
                        text = "INTRODUCE TU OFERTA",
                        fontSize = 20.sp,
                        color = Color.White
                    )
                    IconButton(
                        modifier = Modifier.padding(end=30.dp),
                        onClick = onDismissRequest,
                        colors = IconButtonDefaults.iconButtonColors(contentColor = Color.White)
                    ) {
                        Icon(imageVector = Icons.Default.Close, contentDescription = null)
                    }
                }
                DefaultTextField(
                    modifier = Modifier
                        .fillMaxWidth()
                        .focusRequester(
                            focusRequester
                        )
                        .padding(
                            top = 20.dp,
                            start = 30.dp,
                            end = 30.dp
                        ),
                    value = priceQuery,
                    label = "Valor de Oferta",
                    icon = Icons.Default.Money,
                    onValueChange = {
                        priceQuery = it
                    },
                    keyboardType = KeyboardType.Number,
                    background = Color(0xFFEEEEEE)
                )
                Spacer(modifier = Modifier.weight(1f))
                DefaultButton(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 80.dp, start = 30.dp, end=30.dp),
                    text = "ASIGNAR PRECIO",
                    onClick = {
                        onPriceSelected(priceQuery)
                        onDismissRequest()
                    }
                )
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
        //if(newCameraPosition.zoom < initialCameraPosition.zoom) viewModel.isInteractingWithMap = false
        //if(newCameraPosition.zoom > initialCameraPosition.zoom) viewModel.isInteractingWithMap = false
        //if(newCameraPosition.bearing != initialCameraPosition.bearing) viewModel.isInteractingWithMap = false

        if(cameraMovementReason == CameraMoveStartedReason.GESTURE){
            if(newCameraPosition.target != initialCameraPosition.target){
                //viewModel.isInteractingWithMap = false
                if(viewModel.route.value == null){
                    viewModel.getPlaceFromLatLng(newCameraPosition.target)
                }
            }
        }
        initialCameraPosition = newCameraPosition
    }

    LaunchedEffect(cameraPositionState.isMoving) {
        viewModel.isInteractingWithMap= cameraPositionState.isMoving
        onMapCameraIdle(cameraPositionState.position)

    //if(cameraPositionState.isMoving){
        //    onCameraMoveStart(cameraPositionState.position)
        //}else{
        //    onMapCameraIdle(cameraPositionState.position)
        //}
    }


}