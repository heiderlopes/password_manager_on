package br.com.heiderlopes.passwordmanager.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.navigation.navDeepLink
import br.com.heiderlopes.passwordmanager.ui.screens.home.HomeScreen
import br.com.heiderlopes.passwordmanager.ui.screens.onboarding.OnboardingScreen
import br.com.heiderlopes.passwordmanager.ui.screens.password.create.CreatePasswordScreen
import br.com.heiderlopes.passwordmanager.ui.screens.splash.SplashScreen

@Composable
fun AppNavigation(navController: NavHostController = rememberNavController()) {

    NavHost(
        navController = navController,
        startDestination = Routes.Splash.route
    ) {

        composable(Routes.Splash.route) {
            SplashScreen {
                navController.navigate(Routes.Onboarding.route) {
                    popUpTo(Routes.Splash.route) { inclusive = true}
                }
            }
        }

        composable(Routes.Onboarding.route) {
            OnboardingScreen {
                navController.navigate(Routes.Home.route) {
                    popUpTo(Routes.Onboarding.route) { inclusive = true }
                }
            }
        }

        composable(Routes.Home.route) {
            HomeScreen(
                onCreatePassword = {
                    navController.navigate(Routes.CreatePassword.route)
                },
                onEditPassword = { passwordId ->
                    navController.navigate(Routes.EditPassword.createRoute(passwordId))
                })
        }

        composable(Routes.CreatePassword.route) {
            CreatePasswordScreen(passwordId = null, onNavigateBack = {
                navController.popBackStack()
            })
        }

        composable(
            Routes.EditPassword.route,
            arguments = listOf(
                navArgument("passwordId") {
                    type = NavType.StringType
                }
            ),
            deepLinks = listOf(
                navDeepLink {
                    uriPattern = "https://passwordmanager.heiderlopes.com.br/password/{passwordId}"
                },
                navDeepLink {
                    uriPattern = "passwordmanager://password/{passwordId}"
                }
            )
            ) { backStackEntry ->

            val passwordId = backStackEntry.arguments?.getString("passwordId")

            CreatePasswordScreen(passwordId = passwordId) {
                navController.popBackStack()
            }
        }
    }
}







