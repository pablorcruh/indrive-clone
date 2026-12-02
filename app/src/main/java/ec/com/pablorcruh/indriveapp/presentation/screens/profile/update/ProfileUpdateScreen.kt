package ec.com.pablorcruh.indriveapp.presentation.screens.profile.update

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import ec.com.pablorcruh.indriveapp.presentation.screens.profile.update.components.ProfileUpdateContent
import ec.com.pablorcruh.indriveapp.presentation.screens.profile.update.components.UpdateUser

@Composable
fun ProfileUpdateScreen(
    navHostController: NavHostController,
    userParams: String
){
    Scaffold(
        contentWindowInsets = WindowInsets.navigationBars
    ) {paddingValues ->
        ProfileUpdateContent(
            navHostController,
            paddingValues
        )
    }
    UpdateUser(navHostController = navHostController)
}