package ec.com.pablorcruh.indriveapp.presentation.screens.auth.register.mapper

import ec.com.pablorcruh.indriveapp.domain.model.User
import ec.com.pablorcruh.indriveapp.presentation.screens.auth.register.RegisterState

fun RegisterState.toUser(): User{
    return User(
        name = name,
        lastname = lastName,
        email = email,
        phone = phone,
        password = password
    )
}