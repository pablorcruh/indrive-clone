package ec.com.pablorcruh.indriveapp.data.datasource.remote.service.dto

data class RegisterRequest(
    val name: String,
    val lastname: String,
    val email: String,
    val phone: String,
    val password: String,
    val repitePassword: String
)
