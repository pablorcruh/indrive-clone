package ec.com.pablorcruh.indriveapp.presentation.navigation.graph.client

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import ec.com.pablorcruh.indriveapp.presentation.navigation.Graph
import ec.com.pablorcruh.indriveapp.presentation.navigation.screen.client.home.ClientHomeScreen
import ec.com.pablorcruh.indriveapp.presentation.screens.client.ClientScreen

fun NavGraphBuilder.ClientNavGraph(navHostController: NavHostController){
    navigation(
        route = Graph.CLIENT,
        startDestination = ClientScreen.Home.route
    ){
        composable(route= ClientScreen.Home.route) {
            ClientHomeScreen(navHostController)
        }
    }
}