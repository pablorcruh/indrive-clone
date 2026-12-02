package ec.com.pablorcruh.indriveapp.presentation.screens.profile.update.mapper

import ec.com.pablorcruh.indriveapp.domain.model.User
import ec.com.pablorcruh.indriveapp.presentation.screens.profile.update.ProfileUpdateState

fun ProfileUpdateState.toUser(): User{
    return User(
        name = name,
        lastname = lastname,
        phone = phone,
        image = image
    )
}