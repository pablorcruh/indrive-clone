package ec.com.pablorcruh.indriveapp.domain.usecases.auth

import ec.com.pablorcruh.indriveapp.domain.repository.AuthRepository

class LogoutUseCase(
    private val authRepository: AuthRepository
) {

    suspend operator fun invoke() = authRepository.logout()
}