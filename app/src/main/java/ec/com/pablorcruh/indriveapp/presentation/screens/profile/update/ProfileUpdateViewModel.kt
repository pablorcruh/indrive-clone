package ec.com.pablorcruh.indriveapp.presentation.screens.profile.update

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import ec.com.pablorcruh.indriveapp.domain.model.User
import ec.com.pablorcruh.indriveapp.domain.usecases.user.UserUseCases
import ec.com.pablorcruh.indriveapp.domain.util.Resource
import ec.com.pablorcruh.indriveapp.presentation.screens.profile.update.mapper.toUser
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProfileUpdateViewModel @Inject constructor(
    private val userUsecases: UserUseCases,
    private val savedStateHandle: SavedStateHandle
): ViewModel() {

    var state by mutableStateOf(ProfileUpdateState())
        private set

    var updateResponse by mutableStateOf<Resource<User>?>(null)

    val data = savedStateHandle.get<String>("user")
    val user = User.fromJson(data!!)

    init{
        state = state.copy(
            name = user.name,
            lastname = user.lastname,
            image = user.image,
            phone = user.phone
        )
    }

    fun update() = viewModelScope.launch {
        val result =userUsecases.update(user.id.toString(), state.toUser(), null)
        updateResponse = result
    }

    fun onNameInput(name: String){
        state = state.copy(
            name = name
        )
    }

    fun onLastnameInput(lastname: String){
        state.copy(
            lastname = lastname
        )
    }

    fun onEmailInput(email: String){
        state = state.copy(
            email =  email
        )
    }

    fun onPhoneInput(phone: String){
        state = state.copy(
            phone = phone
        )
    }

}