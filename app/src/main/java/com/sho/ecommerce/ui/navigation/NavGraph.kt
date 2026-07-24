package com.sho.ecommerce.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.sho.ecommerce.ui.screens.*

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object ProductDetail : Screen("productDetail/{id}") {
        fun createRoute(id: Int) = "productDetail/$id"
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

@Composable
fun AppNavGraph() {
    val navController = rememberNavController()

    NavHost(navController, startDestination = Screen.Home.route) {
        composable(Screen.Home.route) {
            HomeScreen(navController)
        }

        composable(
            route = Screen.ProductDetail.route,
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("id") ?: 0
            ProductDetailScreen(id, navController)
        }

        composable(
            route = Screen.Category.route,
            arguments = listOf(navArgument("name") { type = NavType.StringType })
        ) { backStackEntry ->
            val name = backStackEntry.arguments?.getString("name") ?: ""
            CategoryScreen(name, navController)
        }

        composable(
            route = Screen.User.route,
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("id") ?: 0
            UserScreen(id, navController)
        }

        composable(
            route = Screen.Cart.route,
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("id") ?: 0
            CartScreen(id, navController)
        }
    }
}
