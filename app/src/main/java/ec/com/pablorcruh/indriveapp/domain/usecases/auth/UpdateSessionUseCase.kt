package ec.com.pablorcruh.indriveapp.domain.usecases.auth

import ec.com.pablorcruh.indriveapp.domain.model.User
import ec.com.pablorcruh.indriveapp.domain.repository.AuthRepository

class UpdateSessionUseCase(
    private val authRepository: AuthRepository
) {

    suspend operator fun invoke(user: User) = authRepository.updateSession(user)
}