package ec.com.pablorcruh.indriveapp.data.datasource.remote.service

import ec.com.pablorcruh.indriveapp.data.datasource.remote.service.dto.LoginRequest
import ec.com.pablorcruh.indriveapp.data.datasource.remote.service.dto.RegisterRequest
import ec.com.pablorcruh.indriveapp.domain.model.AuthResponse
import ec.com.pablorcruh.indriveapp.domain.model.User
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthService {

    @POST("api/auth/login")
    suspend fun login(
       @Body loginRequest: LoginRequest
    ): Response<AuthResponse>


    @POST("api/auth/register")
    suspend fun register(
        @Body user: User
    ):Response<AuthResponse>
}