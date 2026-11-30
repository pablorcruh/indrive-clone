package ec.com.pablorcruh.indriveapp.presentation.screens.profile.update

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController

@Composable
fun ProfileUpdateScreen(
    navHostController: NavHostController,
    userParams: String
){
    Scaffold() {paddingValues ->
        Text(
            modifier = Modifier.padding(paddingValues),
            text = "ProfileUpdateScreen"
        )
    }

}