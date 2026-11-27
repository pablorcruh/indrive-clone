package ec.com.pablorcruh.indriveapp.data.repository

import android.util.Log
import ec.com.pablorcruh.indriveapp.data.datasource.local.datastore.LocalDatastore
import ec.com.pablorcruh.indriveapp.data.datasource.remote.service.AuthService
import ec.com.pablorcruh.indriveapp.data.datasource.remote.service.dto.LoginRequest
import ec.com.pablorcruh.indriveapp.data.datasource.remote.service.dto.RegisterRequest
import ec.com.pablorcruh.indriveapp.domain.model.AuthResponse
import ec.com.pablorcruh.indriveapp.domain.model.ErrorResponse
import ec.com.pablorcruh.indriveapp.domain.model.User
import ec.com.pablorcruh.indriveapp.domain.repository.AuthRepository
import ec.com.pablorcruh.indriveapp.domain.util.ErrorHelper
import ec.com.pablorcruh.indriveapp.domain.util.Resource
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    private val authService: AuthService,
    private val localDataStore: LocalDatastore
): AuthRepository {

    override suspend fun login(
        email: String,
        password: String
    ): Resource<AuthResponse> {
        return try{
            val result = authService.login(LoginRequest( email, password))
            if(result.isSuccessful){
                Log.d("AuthRepositoryImpl", "Data Success: ${result.body()}")
                Resource.Success(result.body()!!)
            }else{
                val errorResponse: ErrorResponse? = ErrorHelper.handleError(result.errorBody())
                Log.d("AuthRepositoryImpl", "Error en la peticion")
                Resource.Failure(errorResponse?.message ?: "Error desconocido")
            }
        }catch(e: Exception){
            Log.d("AuthRepositoryImpl", "message: ${e}")
            e.printStackTrace()
            Resource.Failure(e.message ?: "Error desconocido")
        } as Resource<AuthResponse>
    }

    override suspend fun register(user: User): Resource<AuthResponse> {
        return try{
            val result = authService.register(user)
            if(result.isSuccessful){
                Log.d("AuthRepositoryImpl", "Data Success: ${result.body()}")
                Resource.Success(result.body()!!)
            }else{
                val errorResponse: ErrorResponse? = ErrorHelper.handleError(result.errorBody())
                Log.d("AuthRepositoryImpl", "Error en la peticion")
                Resource.Failure(errorResponse?.message ?: "Error desconocido")
            }
        }catch(e: Exception){
            Log.d("AuthRepositoryImpl", "message: ${e}")
            e.printStackTrace()
            Resource.Failure(e.message ?: "Error desconocido")
        } as Resource<AuthResponse>
    }

    override suspend fun saveSession(authResponse: AuthResponse) {
        localDataStore.save(authResponse)
    }

    override suspend fun logout() {
        localDataStore.delete()
    }

    override fun getSessionData(): Flow<AuthResponse> = localDataStore.getData()
}