package com.sho.ecommerce.ui.navigation

import android.util.Log
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.sho.ecommerce.ui.screens.*

/**
 * Navigation Tag for Logging
 */
private const val TAG = "AppNavigation"

/**
 *
 * Defines all screen routes and navigation flow of the app.
 * This class is only responsible for managing UI navigation between screens.
 *
 * Note:
 * - Here not define login or not
 * - No API calls are handled here
 * - No data transfer or business logic is written here
 * - No model classes are defined here
 * -
 *
 * Sealed class ensures a restricted and type-safe hierarchy of all screens.
 */
sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Login : Screen("login")
    object Register : Screen("register")
    object Home : Screen("home")
    object ProductDetail : Screen("productDetail/{id}") {
        fun createRoute(id: Int) = "productDetail/$id"//here create id from home screen
    }
    object Category : Screen("category/{name}") {
        fun createRoute(name: String) = "category/$name"
    }
    object User : Screen("user/{id}") {
        fun createRoute(id: Int) = "user/$id"
    }
    object Cart : Screen("cart/{id}") {
        fun createRoute(id: Int) = "cart/$id"
    }
}

/**
 * AppNavGraph - The Central Navigation Hub
 * This is the 'Company Level' way to handle navigation in a single-activity app.
 */
@Composable
fun AppNavGraph() {
    val navController = rememberNavController()

    // Observe and log navigation changes to help debugging in production
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    LaunchedEffect(navBackStackEntry) {
        val route = navBackStackEntry?.destination?.route
        Log.d(TAG, "Navigation Transition -> New Route: $route")
    }

    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route
    ) {
        // 0. Splash Screen
        composable(Screen.Splash.route) {
            SplashScreen(
                onNavigateToHome = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }// Remove Splash from back stack so user cannot go back to it
                    }
                },
                onNavigateToLogin = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }// Remove Splash from back stack so user cannot go back to it
                    }
                }
            )
        }

        // 1. Login Screen
        composable(Screen.Login.route) {
            LoginScreen(
                onNavigateToRegister = { navController.navigate(Screen.Register.route) },
                onLoginSuccess = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                }
            )
        }

        // 0.1 Register Screen zs
        composable(Screen.Register.route) {
            RegisterScreen(
                onNavigateToLogin = { navController.popBackStack() },//click to back press in screen return on Login screen
                onRegisterSuccess = {//after register success go to home screen
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                }
            )
        }

        // 1. Home Screen
        composable(Screen.Home.route) {
            HomeScreen(navController)
        }

        // 2. Product Detail Screen
        composable(
            route = Screen.ProductDetail.route,
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("id") ?: 0
            ProductDetailScreen(id, navController)
        }

        // 3. Category Screen
        composable(
            route = Screen.Category.route,
            arguments = listOf(navArgument("name") { type = NavType.StringType })
        ) { backStackEntry ->
            val name = backStackEntry.arguments?.getString("name") ?: ""
            CategoryScreen(name, navController)
        }

        // 4. User Profile Screen
        composable(
            route = Screen.User.route,
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("id") ?: 0
            UserScreen(id, navController)
        }

        // 5. Cart Screen
        composable(
            route = Screen.Cart.route,
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) {
            CartScreen(navController)
        }
    }
}
