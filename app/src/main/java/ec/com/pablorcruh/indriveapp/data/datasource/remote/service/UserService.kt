package ec.com.pablorcruh.indriveapp.data.datasource.remote.service

import ec.com.pablorcruh.indriveapp.domain.model.User
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.PUT
import retrofit2.http.Path

interface UserService {

    @PUT("api/users/upload/{id}")
    suspend fun update(
        @Path("id") id: String,
        @Body user: User
    ): Response<User>
}