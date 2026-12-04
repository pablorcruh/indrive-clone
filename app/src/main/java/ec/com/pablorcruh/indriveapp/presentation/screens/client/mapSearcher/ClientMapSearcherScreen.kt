package ec.com.pablorcruh.indriveapp.presentation.screens.client.mapSearcher

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts.RequestPermission
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavHostController
import ec.com.pablorcruh.indriveapp.presentation.screens.client.mapSearcher.components.ClientMapSearcherContent

@Composable
fun ClientMapSearcherScreen(
    navHostController: NavHostController,
    viewModel: ClientMapSearcherViewModel = hiltViewModel()
){
    val context = LocalContext.current

    var hasPermission by remember{
        mutableStateOf(
            ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.ACCESS_FINE_LOCATION,
            ) == PackageManager.PERMISSION_GRANTED
        )
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = RequestPermission(),
        onResult = { isGranted ->
            hasPermission = isGranted
            if(isGranted){
                viewModel.startLocationUpdates()
            }
        }
    )

    LaunchedEffect(Unit){
        if(!hasPermission){
            permissionLauncher.launch(Manifest.permission.ACCESS_FINE_LOCATION)
        }else{
            viewModel.startLocationUpdates()
        }
    }

    Scaffold(
        contentWindowInsets = WindowInsets.navigationBars
    ){paddingValues ->
        if(hasPermission){
            ClientMapSearcherContent(navHostController, paddingValues )
        }
    }
}