package ec.com.pablorcruh.indriveapp.domain.usecases.auth

import ec.com.pablorcruh.indriveapp.domain.repository.AuthRepository
import javax.inject.Inject

class LoginUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(email: String, password: String) = authRepository.login(email, password)
}