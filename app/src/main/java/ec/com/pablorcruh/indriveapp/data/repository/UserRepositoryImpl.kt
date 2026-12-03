package ec.com.pablorcruh.indriveapp.data.repository

import android.util.Log
import ec.com.pablorcruh.indriveapp.data.datasource.remote.service.UserService
import ec.com.pablorcruh.indriveapp.data.utils.HandleRequest
import ec.com.pablorcruh.indriveapp.domain.model.User
import ec.com.pablorcruh.indriveapp.domain.repository.UserRepository
import ec.com.pablorcruh.indriveapp.domain.util.Resource
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.File

class UserRepositoryImpl(
    private val userService: UserService
): UserRepository {
    override suspend fun update(
        id: String,
        user: User,
        file: File?
    ): Resource<User> {
        if (file != null) {
            val connection = file.toURI().toURL().openConnection()
            val mimeType = connection.contentType
            val contentType = "text/plain"
            val requestFile = file.asRequestBody(mimeType.toMediaTypeOrNull())
            val fileFormData = MultipartBody.Part.createFormData("file", file.name, requestFile)
            val nameData = user.name.toRequestBody(contentType.toMediaTypeOrNull())
            val lastnameData = user.lastname.toRequestBody(contentType.toMediaTypeOrNull())
            val phoneData = user.phone.toRequestBody(contentType.toMediaTypeOrNull())
            val result = userService.updatewithImage(fileFormData, id,nameData, lastnameData, phoneData)
           return HandleRequest.send(result)
        } else {
            return HandleRequest.send(userService.update(id, user))
        }
    }
}