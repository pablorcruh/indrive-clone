package ec.com.pablorcruh.indriveapp.presentation.navigation.graph.client

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import ec.com.pablorcruh.indriveapp.presentation.navigation.Graph
import ec.com.pablorcruh.indriveapp.presentation.navigation.screen.client.home.ClientHomeScreen
import ec.com.pablorcruh.indriveapp.presentation.screens.client.ClientScreen
import ec.com.pablorcruh.indriveapp.presentation.screens.client.mapSearcher.ClientMapSearcherScreen
import ec.com.pablorcruh.indriveapp.presentation.screens.profile.info.ProfileInfoScreen

@Composable
fun ClientNavGraph(navHostController: NavHostController){
    NavHost(
        navController = navHostController,
        route = Graph.CLIENT,
        startDestination = ClientScreen.MapSearcher.route
    ){
        composable(route = ClientScreen.Profile.route) {
            ProfileInfoScreen(navHostController = navHostController)
        }
        composable(route = ClientScreen.MapSearcher.route){
            ClientMapSearcherScreen(navHostController = navHostController)
        }
    }
}