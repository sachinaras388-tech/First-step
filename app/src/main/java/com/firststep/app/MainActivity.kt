package com.firststep.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.firststep.app.ui.auth.AuthState
import com.firststep.app.ui.auth.AuthViewModel
import com.firststep.app.ui.auth.LoginScreen
import com.firststep.app.ui.auth.OnboardingScreen
import com.firststep.app.ui.unboxing.JobUnboxingScreen
import com.firststep.app.ui.unboxing.ResultScreen
import com.firststep.app.ui.unboxing.TaskDetailScreen
import com.firststep.app.ui.unboxing.UnboxingViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                FirstStepAppContent()
            }
        }
    }
}

private object FirstStepRoutes {
    const val Splash = "splash"
    const val Login = "login"
    const val Onboarding = "onboarding"
    const val Home = "home"
    const val TaskBoard = "task-board"
    const val Profile = "profile"
    const val JobUnboxing = "job-unboxing"
    const val TaskDetail = "task-detail"
    const val Result = "unboxing-result"
}

@Composable
private fun FirstStepAppContent() {
    val navController = rememberNavController()
    val authViewModel: AuthViewModel = hiltViewModel()
    val unboxingViewModel: UnboxingViewModel = hiltViewModel()
    val authState by authViewModel.authState.collectAsState()
    val unboxingState by unboxingViewModel.uiState.collectAsState()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    LaunchedEffect(authState, currentRoute) {
        val destination = when (authState) {
            AuthState.Unauthenticated -> if (
                currentRoute in setOf(
                    FirstStepRoutes.Onboarding,
                    FirstStepRoutes.Home,
                    FirstStepRoutes.TaskBoard,
                    FirstStepRoutes.Profile,
                    FirstStepRoutes.JobUnboxing,
                    FirstStepRoutes.TaskDetail,
                    FirstStepRoutes.Result
                )
            ) FirstStepRoutes.Login else null
            AuthState.NeedsOnboarding -> if (
                currentRoute in setOf(
                    FirstStepRoutes.Splash,
                    FirstStepRoutes.Login,
                    FirstStepRoutes.Home,
                    FirstStepRoutes.TaskBoard,
                    FirstStepRoutes.Profile,
                    FirstStepRoutes.JobUnboxing,
                    FirstStepRoutes.TaskDetail,
                    FirstStepRoutes.Result
                )
            ) FirstStepRoutes.Onboarding else null
            AuthState.Authenticated -> if (
                currentRoute in setOf(
                    FirstStepRoutes.Splash,
                    FirstStepRoutes.Login,
                    FirstStepRoutes.Onboarding
                )
            ) FirstStepRoutes.Home else null
            AuthState.Loading -> null
            is AuthState.Error -> if (currentRoute != FirstStepRoutes.Splash) {
                FirstStepRoutes.Splash
            } else {
                null
            }
        }
        if (destination != null && currentRoute != destination) {
            navController.navigate(destination) {
                popUpTo(FirstStepRoutes.Splash) { inclusive = true }
                launchSingleTop = true
            }
        }
    }

    LaunchedEffect(unboxingState.task, unboxingState.evaluation, currentRoute) {
        when {
            unboxingState.evaluation != null && currentRoute != FirstStepRoutes.Result -> {
                navController.navigate(FirstStepRoutes.Result) {
                    launchSingleTop = true
                }
            }
            unboxingState.task != null &&
                unboxingState.evaluation == null &&
                currentRoute != FirstStepRoutes.TaskDetail -> {
                navController.navigate(FirstStepRoutes.TaskDetail) {
                    launchSingleTop = true
                }
            }
        }
    }

    Scaffold { contentPadding ->
        NavHost(
            navController = navController,
            startDestination = FirstStepRoutes.Splash,
            modifier = Modifier.padding(contentPadding)
        ) {
            composable(FirstStepRoutes.Splash) {
                SplashScreen(authState, authViewModel)
            }
            composable(FirstStepRoutes.Login) {
                LoginScreen(viewModel = authViewModel)
            }
            composable(FirstStepRoutes.Onboarding) {
                OnboardingScreen(viewModel = authViewModel)
            }
            composable(FirstStepRoutes.Home) {
                PlaceholderScreen(
                    title = "Home",
                    description = "Discover your next first experience.",
                    actions = listOf(
                        "Unbox a job 🎁" to FirstStepRoutes.JobUnboxing,
                        "Explore Task Board" to FirstStepRoutes.TaskBoard,
                        "View Profile" to FirstStepRoutes.Profile
                    ),
                    navController = navController
                )
            }
            composable(FirstStepRoutes.TaskBoard) {
                PlaceholderScreen(
                    title = "Task Board",
                    description = "Browse short, real-world tasks.",
                    actions = listOf(
                        "Home" to FirstStepRoutes.Home,
                        "Profile" to FirstStepRoutes.Profile
                    ),
                    navController = navController
                )
            }
            composable(FirstStepRoutes.Profile) {
                PlaceholderScreen(
                    title = "Profile",
                    description = "Your skills and experience will appear here.",
                    actions = listOf(
                        "Home" to FirstStepRoutes.Home,
                        "Task Board" to FirstStepRoutes.TaskBoard
                    ),
                    navController = navController
                )
            }
            composable(FirstStepRoutes.JobUnboxing) {
                JobUnboxingScreen(viewModel = unboxingViewModel)
            }
            composable(FirstStepRoutes.TaskDetail) {
                TaskDetailScreen(
                    viewModel = unboxingViewModel,
                    onBack = {
                        unboxingViewModel.clearSession()
                        navController.popBackStack()
                    }
                )
            }
            composable(FirstStepRoutes.Result) {
                ResultScreen(
                    viewModel = unboxingViewModel,
                    onTryAnotherRole = {
                        unboxingViewModel.clearSession()
                        navController.navigate(FirstStepRoutes.JobUnboxing) {
                            popUpTo(FirstStepRoutes.JobUnboxing) { inclusive = true }
                            launchSingleTop = true
                        }
                    }
                )
            }
        }
    }
}

@Composable
private fun SplashScreen(
    authState: AuthState,
    authViewModel: AuthViewModel
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        when (authState) {
            AuthState.Loading -> Text("Loading FirstStep…")
            is AuthState.Error -> {
                Text(authState.message, color = MaterialTheme.colorScheme.error)
                Button(
                    onClick = authViewModel::retryAuthState,
                    modifier = Modifier.padding(top = 12.dp)
                ) {
                    Text("Retry")
                }
            }
            else -> Text("Welcome to FirstStep")
        }
    }
}

@Composable
private fun PlaceholderScreen(
    title: String,
    description: String,
    actions: List<Pair<String, String>>,
    navController: NavHostController
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = title, style = MaterialTheme.typography.headlineMedium)
        Text(
            text = description,
            modifier = Modifier.padding(top = 8.dp, bottom = 24.dp),
            style = MaterialTheme.typography.bodyLarge
        )
        actions.forEach { (label, route) ->
            Button(
                onClick = { navController.navigate(route) },
                modifier = Modifier.padding(vertical = 4.dp)
            ) {
                Text(label)
            }
        }
    }
}
