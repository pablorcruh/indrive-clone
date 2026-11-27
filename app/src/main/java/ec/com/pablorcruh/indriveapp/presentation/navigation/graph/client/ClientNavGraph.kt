package ec.com.pablorcruh.indriveapp.presentation.navigation.graph.client

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import ec.com.pablorcruh.indriveapp.presentation.navigation.Graph
import ec.com.pablorcruh.indriveapp.presentation.navigation.screen.client.home.ClientHomeScreen
import ec.com.pablorcruh.indriveapp.presentation.screens.client.ClientScreen
import ec.com.pablorcruh.indriveapp.presentation.screens.client.mapSearcher.ClientMapSearcherScreen
import ec.com.pablorcruh.indriveapp.presentation.screens.profile.info.ProfileInfoScreen

fun NavGraphBuilder.ClientNavGraph(navHostController: NavHostController){
    navigation(
        route = Graph.CLIENT,
        startDestination = ClientScreen.Home.route
    ){
        composable(route= ClientScreen.Home.route) {
            ClientHomeScreen(navHostController)
        }
        composable(route = ClientScreen.Profile.route) {
            ProfileInfoScreen(navHostController = navHostController)
        }
        composable(route = ClientScreen.MapSearcher.route){
            ClientMapSearcherScreen(navHostController = navHostController)
        }
    }
}