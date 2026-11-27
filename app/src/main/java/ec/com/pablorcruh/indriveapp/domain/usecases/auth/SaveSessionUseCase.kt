package ec.com.pablorcruh.indriveapp.domain.usecases.auth

import ec.com.pablorcruh.indriveapp.domain.model.AuthResponse
import ec.com.pablorcruh.indriveapp.domain.repository.AuthRepository

class SaveSessionUseCase(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(authResponse: AuthResponse) = authRepository.saveSession(authResponse = authResponse)
}