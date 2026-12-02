package ec.com.pablorcruh.indriveapp.data.repository

import android.util.Log
import ec.com.pablorcruh.indriveapp.data.datasource.remote.service.UserService
import ec.com.pablorcruh.indriveapp.domain.model.ErrorResponse
import ec.com.pablorcruh.indriveapp.domain.model.User
import ec.com.pablorcruh.indriveapp.domain.repository.UserRepository
import ec.com.pablorcruh.indriveapp.domain.util.ErrorHelper
import ec.com.pablorcruh.indriveapp.domain.util.Resource
import java.io.File

class UserRepositoryImpl(
    private val userService: UserService
): UserRepository {
    override suspend fun update(
        id: String,
        user: User,
        file: File?
    ) : Resource<User>{
        return try{
            val result = userService.update(id, user)
            if(result.isSuccessful){
                Resource.Success(result.body()!!)
            }else{
                Log.d("UserRepositoryImpl", "Error en la peticion")
                val errorResponse: ErrorResponse? = ErrorHelper.handleError(result.errorBody())
                Resource.Failure(errorResponse?.message ?: "Error desconocido")
            }

        }catch(e: Exception){
            Log.d("UserRepositoryImpl", "Message: ${e}")
            Log.d("UserRepositoryImpl", "Message cause: ${e.message}")
            e.printStackTrace()
            Resource.Failure(e.message ?: "Error desconocido")
        } as Resource<User>
    }

}