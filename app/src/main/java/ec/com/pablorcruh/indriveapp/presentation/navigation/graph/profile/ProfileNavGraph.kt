package ec.com.pablorcruh.indriveapp.presentation.navigation.graph.profile

import android.R.attr.type
import androidx.navigation.NamedNavArgument
import androidx.navigation.NavArgument
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import androidx.navigation.navigation
import ec.com.pablorcruh.indriveapp.presentation.navigation.Graph
import ec.com.pablorcruh.indriveapp.presentation.navigation.screen.profile.ProfileScreen
import ec.com.pablorcruh.indriveapp.presentation.screens.profile.info.ProfileInfoScreen
import ec.com.pablorcruh.indriveapp.presentation.screens.profile.update.ProfileUpdateScreen

fun NavGraphBuilder.ProfileNavGraph(navHostController: NavHostController) {
    navigation(
        route = Graph.PROFILE,
        startDestination = ProfileScreen.ProfileInfo.route
    ){
        composable(
            route = ProfileScreen.ProfileInfo.route
        ) {
            ProfileInfoScreen(navHostController = navHostController)
        }

        composable(
            route = ProfileScreen.ProfileUpdate.route,
            arguments = listOf(navArgument("user"){
                type = NavType.StringType
            })
        ){
            it.arguments?.getString("user")?.let{user ->
                ProfileUpdateScreen(navHostController = navHostController, userParams = user)
            }
        }

    }
}