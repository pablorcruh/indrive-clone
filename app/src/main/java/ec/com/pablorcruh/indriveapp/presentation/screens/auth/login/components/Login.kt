package ec.com.pablorcruh.indriveapp.presentation.screens.auth.login.components

import android.widget.Toast
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import ec.com.pablorcruh.indriveapp.domain.util.Resource
import ec.com.pablorcruh.indriveapp.presentation.components.DefaultProgressBar
import ec.com.pablorcruh.indriveapp.presentation.screens.auth.login.LoginViewModel

@Composable
fun Login(viewModel: LoginViewModel = hiltViewModel()){
    val context = LocalContext.current
    when(val response =  viewModel.loginResponse){
        Resource.Loading -> {
            DefaultProgressBar()
        }
        is Resource.Success -> {
            Toast.makeText(context, "Login Exitoso", Toast.LENGTH_LONG).show()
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