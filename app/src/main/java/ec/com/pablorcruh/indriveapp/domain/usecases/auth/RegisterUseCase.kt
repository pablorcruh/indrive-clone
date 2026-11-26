package ec.com.pablorcruh.indriveapp.domain.usecases.auth

import ec.com.pablorcruh.indriveapp.domain.model.User
import ec.com.pablorcruh.indriveapp.domain.repository.AuthRepository

class RegisterUseCase(private val repository: AuthRepository ) {

    suspend operator fun invoke(user: User) = repository.register(user)
}