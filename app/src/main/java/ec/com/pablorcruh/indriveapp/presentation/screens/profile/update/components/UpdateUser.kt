package ec.com.pablorcruh.indriveapp.presentation.screens.profile.update.components

import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavHostController
import ec.com.pablorcruh.indriveapp.domain.util.Resource
import ec.com.pablorcruh.indriveapp.presentation.components.DefaultProgressBar
import ec.com.pablorcruh.indriveapp.presentation.screens.profile.update.ProfileUpdateViewModel

@Composable
fun UpdateUser(
    navHostController: NavHostController,
    viewModel: ProfileUpdateViewModel = hiltViewModel()
){
    val context = LocalContext.current
    when(val response = viewModel.updateResponse){
        Resource.Loading -> {
            DefaultProgressBar()
        }
        is Resource.Success -> {
            viewModel.updateUserSession(response.data)
            Toast.makeText(context, "La informacion se actualizo", Toast.LENGTH_LONG).show()
        }
        is Resource.Failure -> {
            Toast.makeText(context, response.message.toString(), Toast.LENGTH_LONG).show()
        }
        else -> {
            if(response != null){
                Toast.makeText(context, "Error Desconocido", Toast.LENGTH_LONG).show()
            }
        }
    }
}