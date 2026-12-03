package ec.com.pablorcruh.indriveapp.data.repository

import ec.com.pablorcruh.indriveapp.data.datasource.local.datastore.LocalDatastore
import ec.com.pablorcruh.indriveapp.data.datasource.remote.service.AuthService
import ec.com.pablorcruh.indriveapp.data.datasource.remote.service.dto.LoginRequest
import ec.com.pablorcruh.indriveapp.data.utils.HandleRequest
import ec.com.pablorcruh.indriveapp.domain.model.AuthResponse
import ec.com.pablorcruh.indriveapp.domain.model.User
import ec.com.pablorcruh.indriveapp.domain.repository.AuthRepository
import ec.com.pablorcruh.indriveapp.domain.util.Resource
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    private val authService: AuthService,
    private val localDataStore: LocalDatastore
): AuthRepository {

    override suspend fun login(
        email: String,
        password: String
    ): Resource<AuthResponse> = HandleRequest.send(authService.login(LoginRequest(email, password)))

    override suspend fun register(user: User): Resource<AuthResponse> = HandleRequest.send(authService.register(user))

    override suspend fun saveSession(authResponse: AuthResponse) {
        localDataStore.save(authResponse)
    }

    override suspend fun updateSession(user: User) {
        localDataStore.update(user)
    }

    override suspend fun logout() {
        localDataStore.delete()
    }

    override fun getSessionData(): Flow<AuthResponse> = localDataStore.getData()
}