package ec.com.pablorcruh.indriveapp.presentation.screens.profile.update

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import ec.com.pablorcruh.indriveapp.domain.model.User
import ec.com.pablorcruh.indriveapp.domain.usecases.auth.AuthUseCases
import ec.com.pablorcruh.indriveapp.domain.usecases.user.UserUseCases
import ec.com.pablorcruh.indriveapp.domain.util.Resource
import ec.com.pablorcruh.indriveapp.presentation.screens.profile.update.mapper.toUser
import ec.com.pablorcruh.indriveapp.presentation.util.ComposeFileProvider
import ec.com.pablorcruh.indriveapp.presentation.util.ResultingActivityHandler
import kotlinx.coroutines.launch
import java.io.File
import javax.inject.Inject

@HiltViewModel
class ProfileUpdateViewModel @Inject constructor(
    private val authUsecases: AuthUseCases,
    private val userUsecases: UserUseCases,
    private val savedStateHandle: SavedStateHandle,
    @ApplicationContext private val context: Context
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

    var file: File? = null
    val resultingActivityHandler= ResultingActivityHandler()


    fun onSubmitUpdate(){
        if(file == null){
            update()
        }else{
            updateWithImage()
        }
    }

    fun updateWithImage() = viewModelScope.launch {
        updateResponse = Resource.Loading
        val result = userUsecases.update(user.id.toString(), state.toUser(), file)
        updateResponse = result
    }

    fun update() = viewModelScope.launch {
        updateResponse = Resource.Loading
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

    fun pickImage() = viewModelScope.launch {
        val result = resultingActivityHandler.getContent("image/*")
        if(result != null){
            file = ComposeFileProvider.createFileFromUri(context, result)
            state = state.copy(image = result.toString())
        }
    }

    fun takePhoto() = viewModelScope.launch{
        val result = resultingActivityHandler.takePicturePreview()
        if(result !=null){
            state = state.copy(image = ComposeFileProvider.getPathFromBitmap(context, result))
            file = File(state.image)
        }
    }


    fun updateUserSession(userResponse: User) = viewModelScope.launch {
        authUsecases.updateSession(userResponse)
    }
}