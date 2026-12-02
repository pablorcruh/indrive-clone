package ec.com.pablorcruh.indriveapp.presentation.screens.profile.update

data class ProfileUpdateState(
    val name: String = "",
    val lastname: String = "",
    val image: String? = null,
    val email: String = "",
    val phone: String = ""
)
