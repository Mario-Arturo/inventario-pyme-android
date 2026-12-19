
package com.mario.inventariopyme.view

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.mario.inventariopyme.data.PreferenciasManager

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    val context = LocalContext.current

    val preferenciasManager = remember {
        PreferenciasManager(context)
    }

    val pantallaInicial = if (
        preferenciasManager.onboardingCompletado()
    ) {
        "login"
    } else {
        "onboarding"
    }

    NavHost(
        navController = navController,
        startDestination = pantallaInicial
    ) {

        composable("onboarding") {
            OnboardingScreen(
                onFinish = {
                    preferenciasManager.guardarOnboardingCompletado()

                    navController.navigate("login") {
                        popUpTo("onboarding") {
                            inclusive = true
                        }
                    }
                }
            )
        }

        composable("login") {
            LoginScreen(navController)
        }

        composable("productos") {
            ProductoListScreen(navController)
        }

        composable("addProducto") {
            AddProductoScreen(navController)
        }
    }
}
