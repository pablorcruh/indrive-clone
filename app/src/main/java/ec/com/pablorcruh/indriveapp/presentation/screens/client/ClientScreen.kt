package ec.com.pablorcruh.indriveapp.presentation.screens.client

sealed class ClientScreen(val route: String) {
    object Home: ClientScreen("/client/home")
    object Profile: ClientScreen("/client/profile")
    object MapSearcher: ClientScreen("/client/map/searcher")
}