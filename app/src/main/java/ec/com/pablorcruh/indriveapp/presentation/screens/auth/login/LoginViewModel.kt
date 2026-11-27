package ec.com.pablorcruh.indriveapp.presentation.screens.auth.login

import android.util.Log
import android.util.Patterns
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import ec.com.pablorcruh.indriveapp.domain.model.AuthResponse
import ec.com.pablorcruh.indriveapp.domain.usecases.auth.AuthUseCases
import ec.com.pablorcruh.indriveapp.domain.util.Resource
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val authUseCases: AuthUseCases
): ViewModel() {

    var state by mutableStateOf(LoginState())
        private set

    var errorMessage by mutableStateOf("")

    var loginResponse by mutableStateOf<Resource<AuthResponse>?>(null)
        private set

    init{
        getSessionData()
    }

    fun onEmailInput(email: String){
        state = state.copy(email = email)
    }

    fun onPasswordInput(password: String){
        state = state.copy(password = password)
    }

    fun onLoginSubmit() = viewModelScope.launch{
        if(isValidForm()){
            loginResponse = Resource.Loading
            val result = authUseCases.login(
                state.email,
                state.password
            )
            loginResponse = result
        }
    }

    fun saveSession(authResponse: AuthResponse) = viewModelScope.launch {
        authUseCases.saveSession(authResponse)
    }

    fun getSessionData() = viewModelScope.launch{
        authUseCases.getSession().collect(){data ->
            Log.d("LoginViewModel", "Datos de Sesison: ${data}")
            if(!data.token.isNullOrBlank()){
                loginResponse = Resource.Success(data)
            }
        }
    }
    fun isValidForm(): Boolean{
        errorMessage = ""
        if(state.email.isEmpty()){
            errorMessage = "Ingresar Email"
            return false
        }
        if(state.password.isEmpty()){
            errorMessage ="Ingresar Password"
            return false
        }

        if(!Patterns.EMAIL_ADDRESS.matcher(state.email).matches()){
            errorMessage = "Email con formato no valido"
            return false
        }
        if(state.password.length < 6){
            errorMessage = "El password debe tener al menos 6 caracteres"
            return false
        }
        return true
    }
}