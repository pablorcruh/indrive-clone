package ec.com.pablorcruh.indriveapp.domain.util

import android.util.Log
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import ec.com.pablorcruh.indriveapp.domain.model.ErrorResponse
import okhttp3.ResponseBody

object ErrorHelper {

    fun handleError(errorBody: ResponseBody?): ErrorResponse?{
        return try{
            errorBody?.source()?.let{
                val moshi = Moshi.Builder().addLast(KotlinJsonAdapterFactory())
                    .build()
                val moshiAdapter = moshi.adapter(ErrorResponse::class.java)
                moshiAdapter.fromJson(it)
            }
        }catch(e: Exception){
            Log.d("ErrorHelper", "Error: ${e.message}")
            null
        }
    }
}