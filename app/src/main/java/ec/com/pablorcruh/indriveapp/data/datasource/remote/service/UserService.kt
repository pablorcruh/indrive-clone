package ec.com.pablorcruh.indriveapp.data.datasource.remote.service

import ec.com.pablorcruh.indriveapp.domain.model.User
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.Multipart
import retrofit2.http.PUT
import retrofit2.http.Part
import retrofit2.http.Path

interface UserService {

    @PUT("api/users/upload/{id}")
    suspend fun update(
        @Path("id") id: String,
        @Body user: User
    ): Response<User>

    @Multipart
    @PUT("api/users/upload/{id}")
    suspend fun updatewithImage(
        @Part file: MultipartBody.Part,
        @Path("id")id :String,
        @Part("name") name: RequestBody,
        @Part("lastname") lastname: RequestBody,
        @Part("phone") phone: RequestBody
    ): Response<User>
}