package ec.com.pablorcruh.indriveapp.domain.model

import com.google.gson.Gson

data class AuthResponse(
    val token: String? = null,
    val user: User? = null
){
    fun toJson(): String = Gson().toJson(this)

    companion object{
        fun fromJson(data: String): AuthResponse = Gson().fromJson(data, AuthResponse::class.java)
    }
}