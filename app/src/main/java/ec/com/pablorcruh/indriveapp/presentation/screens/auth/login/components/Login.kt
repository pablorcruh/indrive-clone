package ec.com.pablorcruh.indriveapp.presentation.screens.auth.login.components

import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavHostController
import ec.com.pablorcruh.indriveapp.domain.util.Resource
import ec.com.pablorcruh.indriveapp.presentation.components.DefaultProgressBar
import ec.com.pablorcruh.indriveapp.presentation.navigation.Graph
import ec.com.pablorcruh.indriveapp.presentation.screens.auth.login.LoginViewModel

@Composable
fun Login(navHostController: NavHostController, viewModel: LoginViewModel = hiltViewModel()){
    val context = LocalContext.current
    when(val response =  viewModel.loginResponse){
        Resource.Loading -> {
            DefaultProgressBar()
        }
        is Resource.Success -> {
            LaunchedEffect(Unit){
                viewModel.saveSession(response.data)
                navHostController.navigate(Graph.CLIENT){
                    popUpTo(Graph.AUTH){
                        inclusive = true
                    }
                }
            }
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