package ec.com.pablorcruh.indriveapp.domain.usecases.user

import ec.com.pablorcruh.indriveapp.domain.model.User
import ec.com.pablorcruh.indriveapp.domain.repository.UserRepository
import java.io.File

class UserUpdateUseCase(
    private val userRepository: UserRepository
) {

    suspend operator fun invoke(id: String, user: User, file: File?) = userRepository.update(id, user, file)
}