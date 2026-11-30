package ec.com.pablorcruh.indriveapp.presentation.navigation.screen.client

sealed class ClientScreen(val route: String) {
    object MapSearcher: ClientScreen("/client/map/searcher")
}