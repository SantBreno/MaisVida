package com.devsant.maisvida.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.devsant.maisvida.ui.screens.AddDonorScreen
import com.devsant.maisvida.ui.screens.HomeScreen
import com.devsant.maisvida.ui.screens.SignInScreen
import com.devsant.maisvida.ui.screens.SignUpScreen
import com.devsant.maisvida.viewmodel.DonorViewModel

@Composable
fun AppNavigation(
    modifier: Modifier = Modifier,
    viewModel: DonorViewModel = viewModel()
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "sign_in"
    ) {
        composable("sign_in") {
            SignInScreen(navController)
        }
        composable("sign_up") {
            SignUpScreen(navController)
        }
        composable("add_donor") {
            AddDonorScreen(navController)
        }
        composable("home") {
            HomeScreen(navController = navController)
        }
    }
}