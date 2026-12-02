package ec.com.pablorcruh.indriveapp.domain.repository

import ec.com.pablorcruh.indriveapp.domain.model.User
import ec.com.pablorcruh.indriveapp.domain.util.Resource
import java.io.File

interface UserRepository {

    suspend fun update(id: String, user: User, file: File?): Resource<User>
}