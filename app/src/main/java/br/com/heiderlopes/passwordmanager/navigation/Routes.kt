package br.com.heiderlopes.passwordmanager.navigation

sealed class Routes(val route: String) {
    object Splash : Routes("splash")
    object Onboarding : Routes("onboarding")
    object Home : Routes("home")
    object CreatePassword : Routes("create_password")
    object EditPassword :

        Routes("edit_password/{passwordId}") {
        fun createRoute(passwordId: String): String {
            return "edit_password/$passwordId"
        }
    }
}