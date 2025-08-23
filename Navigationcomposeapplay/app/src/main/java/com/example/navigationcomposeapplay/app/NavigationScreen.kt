package com.example.navigationcomposeapplay.app
import androidx.navigation.compose.composable
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.navArgument
import com.example.navigationcomposeapplay.nextPage.NextPageScreen

@Composable
fun AppNavHost(navController: NavHostController, viewModel: HomeScreenViewModel) {
NavHost(navController = navController , startDestination = "home"){
 composable ("home"){
  HomeScreen(navController, viewModel)
 }
 composable (route = "next_page/{name}/{email}",
  arguments = listOf(
   navArgument("name"){type = NavType.StringType},
   navArgument ("email"){type = NavType.StringType  }
   )
)
 {
  backStackEntry ->
  val username = backStackEntry.arguments?.getString("name")
  val email = backStackEntry.arguments?.getString("email")
  NextPageScreen(username,email)
 }}}

