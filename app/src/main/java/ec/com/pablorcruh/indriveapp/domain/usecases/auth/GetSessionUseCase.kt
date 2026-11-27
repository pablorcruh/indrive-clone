package ec.com.pablorcruh.indriveapp.domain.usecases.auth

import ec.com.pablorcruh.indriveapp.domain.repository.AuthRepository

class GetSessionUseCase(
    private val authRepository: AuthRepository
) {

    operator fun invoke() = authRepository.getSessionData()
}