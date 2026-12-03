package ec.com.pablorcruh.indriveapp.data.utils

import android.util.Log
import ec.com.pablorcruh.indriveapp.domain.model.ErrorResponse
import ec.com.pablorcruh.indriveapp.domain.util.ErrorHelper
import ec.com.pablorcruh.indriveapp.domain.util.Resource
import retrofit2.HttpException
import retrofit2.Response
import java.io.IOException

object HandleRequest {
    fun<T> send(result: Response<T>, tag: String = "HandleRequest"): Resource<T>{
        return try{
            if(result.isSuccessful){
                Log.d(tag, "Data Success: ${result.body()}")
                Resource.Success(result.body()!!)
            }else{
                val errorResponse: ErrorResponse? = ErrorHelper.handleError(result.errorBody())
                Log.d(tag, "Error en la peticion")
                Resource.Failure(errorResponse?.message ?: "Error desconocido")
            }
        }catch(e: HttpException){
            Log.d("${tag}: HttpException", "message: ${e}")
            e.printStackTrace()
            Resource.Failure(e.message ?: "Error desconocido")
        } catch(e: IOException){
            Log.d("${tag}:IOException", "message: ${e}")
            e.printStackTrace()
            Resource.Failure(e.message ?: "Error desconocido")
        } catch(e: Exception){
            Log.d(tag, "message: ${e}")
            e.printStackTrace()
            Resource.Failure(e.message ?: "Error desconocido")
        } as Resource<T>
    }
}