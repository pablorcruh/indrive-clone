package ec.com.pablorcruh.indriveapp.presentation.screens.profile.info

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import ec.com.pablorcruh.indriveapp.domain.model.User
import ec.com.pablorcruh.indriveapp.domain.usecases.auth.AuthUseCases
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProfileInfoViewModel @Inject constructor(
    private val authUseCases: AuthUseCases
): ViewModel() {

    var user by mutableStateOf<User?>(null)
        private set

    init{
        getSessionData()
    }

    fun getSessionData() = viewModelScope.launch {
        authUseCases.getSession().collect { data ->
            user = data.user
        }
    }

    fun logout() = viewModelScope.launch {
        authUseCases.logout()
    }
}