package mx.edu.utez.calculadoramvvm.ui

import SettingsScreen
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import mx.edu.utez.calculadoramvvm.ui.screens.CajitaDecolorScreen
import mx.edu.utez.calculadoramvvm.ui.screens.CalculatorScreen
import mx.edu.utez.calculadoramvvm.ui.screens.ForgotPasswordScreen
import mx.edu.utez.calculadoramvvm.ui.screens.HomeScreen
import mx.edu.utez.calculadoramvvm.ui.screens.IncubadoraScreen
import mx.edu.utez.calculadoramvvm.ui.screens.LoginScreen
import mx.edu.utez.calculadoramvvm.ui.screens.MenuScreen
import mx.edu.utez.calculadoramvvm.ui.screens.PersonaScreen
import mx.edu.utez.calculadoramvvm.ui.screens.RegisterScreen
import mx.edu.utez.calculadoramvvm.ui.screens.TicTacToeScreen
import mx.edu.utez.calculadoramvvm.ui.screens.UserScreen
import mx.edu.utez.calculadoramvvm.viewmodel.CalculatorViewModel
import mx.edu.utez.calculadoramvvm.viewmodel.IncubadoraViewModel
import mx.edu.utez.calculadoramvvm.viewmodel.MenuViewModel
import mx.edu.utez.calculadoramvvm.viewmodel.PersonaViewModel
import mx.edu.utez.calculadoramvvm.viewmodel.TicTacToeViewModel
import mx.edu.utez.calculadoramvvm.viewmodel.UserListViewModel
import mx.edu.utez.gato.viewmodel.LoginViewModel

@Composable
fun Navigation() {
    val navController = rememberNavController()

    // 1. Se cambia la ruta inicial a "settings" para que sea la primera pantalla.
    NavHost(navController = navController, startDestination = "settings") {


        composable("settings") {
            SettingsScreen()
        }

        // La ruta "login" ahora es una pantalla secundaria.
        composable("login") {
            val viewModel: LoginViewModel = viewModel()
            LoginScreen(viewModel = viewModel, navController = navController)
        }

        // El resto de las rutas se mantienen igual.
        composable("forgot_password") { ForgotPasswordScreen(navController) }
        composable("register") { RegisterScreen(navController) }
        composable("home") { HomeScreen(navController) }

        composable("calculator") {
            val viewModel: CalculatorViewModel = viewModel()
            CalculatorScreen(viewModel = viewModel, navController = navController)
        }

        composable("tictactoe") {
            val viewModel: TicTacToeViewModel = viewModel()
            TicTacToeScreen(viewModel = viewModel, navController = navController)
        }

        composable("incubadora") {
            val viewModel: IncubadoraViewModel = viewModel()
            IncubadoraScreen(viewModel = viewModel, navController = navController)
        }

        composable("menu") {
            val viewModel: MenuViewModel = viewModel()
            MenuScreen(viewModel = viewModel, navController = navController)
        }

        composable("verUsuarios"){
            val viewModel: UserListViewModel = viewModel()
            UserScreen(viewModel, navController=navController)
        }

        composable("verPersona"){
            val viewModel: PersonaViewModel = viewModel()
            PersonaScreen(viewModel, navController=navController)
        }

        composable("verCajita"){
            CajitaDecolorScreen(navController)
        }
    }
}
