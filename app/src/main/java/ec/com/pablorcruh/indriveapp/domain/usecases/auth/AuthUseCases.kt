package ec.com.pablorcruh.indriveapp.domain.usecases.auth

data class AuthUseCases(
    val login: LoginUseCase,
    val register: RegisterUseCase,
    val saveSession: SaveSessionUseCase,
    val getSession: GetSessionUseCase,
    val logout: LogoutUseCase,
    val updateSession: UpdateSessionUseCase
)