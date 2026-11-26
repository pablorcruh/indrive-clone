package ec.com.pablorcruh.indriveapp.domain.model

data class AuthResponse(
    val token: String? = null,
    val user: User? = null
)