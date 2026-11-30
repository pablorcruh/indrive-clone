package ec.com.pablorcruh.indriveapp.presentation.screens.profile.info

import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import ec.com.pablorcruh.indriveapp.presentation.screens.profile.components.ProfileInfoContent

@Composable
fun ProfileInfoScreen(navHostController: NavHostController){
    Scaffold{ paddingValues ->
        ProfileInfoContent(navHostController, paddingValues)
    }
}