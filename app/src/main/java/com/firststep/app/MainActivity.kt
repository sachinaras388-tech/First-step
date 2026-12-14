package com.firststep.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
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
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.NavType
import androidx.navigation.navArgument
import com.firststep.app.ui.auth.AuthState
import com.firststep.app.ui.auth.AuthViewModel
import com.firststep.app.ui.auth.LoginScreen
import com.firststep.app.ui.auth.OnboardingScreen
import com.firststep.app.ui.components.GlobalLoadingErrorHost
import com.firststep.app.ui.home.HomeScreen
import com.firststep.app.ui.settings.SettingsScreen
import com.firststep.app.ui.settings.SettingsViewModel
import com.firststep.app.ui.unboxing.JobUnboxingScreen
import com.firststep.app.ui.unboxing.ResultScreen
import com.firststep.app.ui.unboxing.TaskDetailScreen as UnboxingTaskDetailScreen
import com.firststep.app.ui.unboxing.UnboxingViewModel
import com.firststep.app.ui.tasks.MyTasksScreen
import com.firststep.app.ui.tasks.TaskBoardScreen
import com.firststep.app.ui.tasks.TaskPostScreen
import com.firststep.app.ui.tasks.TaskViewModel
import com.firststep.app.ui.tasks.TaskAcceptScreen as MarketplaceTaskAcceptScreen
import com.firststep.app.ui.reviews.PostReviewScreen
import com.firststep.app.ui.reviews.ReviewDetailScreen
import com.firststep.app.ui.reviews.ReviewViewModel
import com.firststep.app.ui.reviews.StreetReviewFeedScreen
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
    const val Settings = "settings"
    const val JobUnboxing = "job-unboxing"
    const val UnboxingTaskDetail = "unboxing-task-detail"
    const val Result = "unboxing-result"
    const val PostTask = "post-task"
    const val MyTasks = "my-tasks"
    const val MarketplaceTaskDetail = "marketplace-task-detail/{taskId}"
    const val StreetReviewFeed = "street-review-feed"
    const val PostReview = "post-review"
    const val ReviewDetail = "review-detail/{postId}"
}

private data class AppTab(
    val route: String,
    val label: String,
    val emoji: String
)

private val appTabs = listOf(
    AppTab(FirstStepRoutes.Home, "Home", "🏠"),
    AppTab(FirstStepRoutes.TaskBoard, "Tasks", "💸"),
    AppTab(FirstStepRoutes.JobUnboxing, "Unbox", "🎁"),
    AppTab(FirstStepRoutes.StreetReviewFeed, "Reviews", "🥊"),
    AppTab(FirstStepRoutes.Settings, "Settings", "⚙️")
)

private fun selectedTabRoute(route: String?): String = when (route) {
    FirstStepRoutes.TaskBoard,
    FirstStepRoutes.PostTask,
    FirstStepRoutes.MyTasks,
    FirstStepRoutes.MarketplaceTaskDetail -> FirstStepRoutes.TaskBoard
    FirstStepRoutes.JobUnboxing,
    FirstStepRoutes.UnboxingTaskDetail,
    FirstStepRoutes.Result -> FirstStepRoutes.JobUnboxing
    FirstStepRoutes.StreetReviewFeed,
    FirstStepRoutes.PostReview,
    FirstStepRoutes.ReviewDetail -> FirstStepRoutes.StreetReviewFeed
    FirstStepRoutes.Profile,
    FirstStepRoutes.Settings -> FirstStepRoutes.Settings
    else -> FirstStepRoutes.Home
}

@Composable
private fun FirstStepAppContent() {
    val navController = rememberNavController()
    val authViewModel: AuthViewModel = hiltViewModel()
    val unboxingViewModel: UnboxingViewModel = hiltViewModel()
    val taskViewModel: TaskViewModel = hiltViewModel()
    val reviewViewModel: ReviewViewModel = hiltViewModel()
    val settingsViewModel: SettingsViewModel = hiltViewModel()
    val authState by authViewModel.authState.collectAsState()
    val authUiState by authViewModel.uiState.collectAsState()
    val unboxingState by unboxingViewModel.uiState.collectAsState()
    val taskState by taskViewModel.uiState.collectAsState()
    val reviewState by reviewViewModel.uiState.collectAsState()
    val settingsState by settingsViewModel.uiState.collectAsState()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val globalLoading = authState == AuthState.Loading ||
        authUiState.isLoading ||
        unboxingState.isLoading ||
        settingsState.isLoading ||
        settingsState.isSaving ||
        settingsState.isDeletingAccount ||
        taskState.isSaving ||
        reviewState.isSaving ||
        (currentRoute == FirstStepRoutes.TaskBoard && taskState.isBoardLoading) ||
        (currentRoute == FirstStepRoutes.MyTasks && taskState.isMyTasksLoading) ||
        (currentRoute == FirstStepRoutes.StreetReviewFeed && reviewState.isPostLoading) ||
        (currentRoute == FirstStepRoutes.ReviewDetail && reviewState.areRoastsLoading)
    val globalError = settingsState.errorMessage
        ?: authUiState.errorMessage
        ?: unboxingState.errorMessage
        ?: taskState.errorMessage
        ?: reviewState.errorMessage
    val dismissGlobalError = when {
        settingsState.errorMessage != null -> settingsViewModel::clearError
        authUiState.errorMessage != null -> authViewModel::clearError
        unboxingState.errorMessage != null -> unboxingViewModel::clearError
        taskState.errorMessage != null -> taskViewModel::clearError
        reviewState.errorMessage != null -> reviewViewModel::clearError
        else -> ({})
    }

    LaunchedEffect(authState) {
        if (authState == AuthState.Authenticated) {
            taskViewModel.startObservingTasks()
            reviewViewModel.startObservingReviews()
        } else {
            taskViewModel.stopObservingTasks()
            reviewViewModel.stopObservingReviews()
            unboxingViewModel.clearSession()
        }
    }

    LaunchedEffect(authState, currentRoute) {
        val destination = when (authState) {
            AuthState.Unauthenticated -> if (
                currentRoute in setOf(
                    FirstStepRoutes.Onboarding,
                    FirstStepRoutes.Home,
                    FirstStepRoutes.TaskBoard,
                    FirstStepRoutes.Profile,
                    FirstStepRoutes.Settings,
                    FirstStepRoutes.JobUnboxing,
                    FirstStepRoutes.UnboxingTaskDetail,
                    FirstStepRoutes.Result,
                    FirstStepRoutes.PostTask,
                    FirstStepRoutes.MyTasks,
                    FirstStepRoutes.MarketplaceTaskDetail,
                    FirstStepRoutes.StreetReviewFeed,
                    FirstStepRoutes.PostReview,
                    FirstStepRoutes.ReviewDetail
                )
            ) FirstStepRoutes.Login else null
            AuthState.NeedsOnboarding -> if (
                currentRoute in setOf(
                    FirstStepRoutes.Splash,
                    FirstStepRoutes.Login,
                    FirstStepRoutes.Home,
                    FirstStepRoutes.TaskBoard,
                    FirstStepRoutes.Profile,
                    FirstStepRoutes.Settings,
                    FirstStepRoutes.JobUnboxing,
                    FirstStepRoutes.UnboxingTaskDetail,
                    FirstStepRoutes.Result,
                    FirstStepRoutes.PostTask,
                    FirstStepRoutes.MyTasks,
                    FirstStepRoutes.MarketplaceTaskDetail,
                    FirstStepRoutes.StreetReviewFeed,
                    FirstStepRoutes.PostReview,
                    FirstStepRoutes.ReviewDetail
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
                popUpTo(currentRoute ?: FirstStepRoutes.Splash) { inclusive = true }
                launchSingleTop = true
            }
        }
    }

    LaunchedEffect(unboxingState.task, unboxingState.evaluation) {
        when {
            unboxingState.evaluation != null -> {
                navController.navigate(FirstStepRoutes.Result) {
                    launchSingleTop = true
                }
            }
            unboxingState.task != null &&
                unboxingState.evaluation == null -> {
                navController.navigate(FirstStepRoutes.UnboxingTaskDetail) {
                    launchSingleTop = true
                }
            }
        }
    }

    Scaffold(
        bottomBar = {
            if (authState == AuthState.Authenticated) {
                val selectedRoute = selectedTabRoute(currentRoute)
                NavigationBar {
                    appTabs.forEach { tab ->
                        NavigationBarItem(
                            selected = selectedRoute == tab.route,
                            onClick = {
                                if (selectedRoute != tab.route) {
                                    navController.navigate(tab.route) {
                                        popUpTo(FirstStepRoutes.Home) { saveState = true }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                }
                            },
                            icon = { Text(tab.emoji) },
                            label = { Text(tab.label) }
                        )
                    }
                }
            }
        }
    ) { contentPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(contentPadding)
        ) {
            NavHost(
                navController = navController,
                startDestination = FirstStepRoutes.Splash,
                modifier = Modifier.fillMaxSize()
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
                HomeScreen(
                    onOpenUnboxing = { navController.navigate(FirstStepRoutes.JobUnboxing) },
                    onOpenTaskBoard = { navController.navigate(FirstStepRoutes.TaskBoard) },
                    onOpenMyTasks = { navController.navigate(FirstStepRoutes.MyTasks) },
                    onOpenReviews = { navController.navigate(FirstStepRoutes.StreetReviewFeed) }
                )
            }
            composable(FirstStepRoutes.TaskBoard) {
                TaskBoardScreen(
                    viewModel = taskViewModel,
                    onTaskSelected = { taskId ->
                        navController.navigate(
                            FirstStepRoutes.MarketplaceTaskDetail.replace(
                                "{taskId}",
                                android.net.Uri.encode(taskId)
                            )
                        )
                    },
                    onPostTask = { navController.navigate(FirstStepRoutes.PostTask) },
                    onMyTasks = { navController.navigate(FirstStepRoutes.MyTasks) }
                )
            }
            composable(FirstStepRoutes.Profile) {
                SettingsScreen(viewModel = settingsViewModel)
            }
            composable(FirstStepRoutes.Settings) {
                SettingsScreen(viewModel = settingsViewModel)
            }
            composable(FirstStepRoutes.JobUnboxing) {
                JobUnboxingScreen(viewModel = unboxingViewModel)
            }
            composable(FirstStepRoutes.UnboxingTaskDetail) {
                UnboxingTaskDetailScreen(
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
            composable(FirstStepRoutes.PostTask) {
                TaskPostScreen(
                    viewModel = taskViewModel,
                    onTaskPosted = {
                        navController.navigate(FirstStepRoutes.TaskBoard) {
                            popUpTo(FirstStepRoutes.TaskBoard) { inclusive = false }
                            launchSingleTop = true
                        }
                    }
                )
            }
            composable(FirstStepRoutes.MyTasks) {
                MyTasksScreen(
                    viewModel = taskViewModel,
                    onTaskSelected = { taskId ->
                        navController.navigate(
                            FirstStepRoutes.MarketplaceTaskDetail.replace(
                                "{taskId}",
                                android.net.Uri.encode(taskId)
                            )
                        )
                    }
                )
            }
            composable(FirstStepRoutes.StreetReviewFeed) {
                StreetReviewFeedScreen(
                    viewModel = reviewViewModel,
                    onPostReview = { navController.navigate(FirstStepRoutes.PostReview) },
                    onReviewSelected = { postId ->
                        navController.navigate(
                            FirstStepRoutes.ReviewDetail.replace(
                                "{postId}",
                                android.net.Uri.encode(postId)
                            )
                        )
                    }
                )
            }
            composable(FirstStepRoutes.PostReview) {
                PostReviewScreen(
                    viewModel = reviewViewModel,
                    onReviewPosted = { postId ->
                        navController.navigate(
                            FirstStepRoutes.ReviewDetail.replace(
                                "{postId}",
                                android.net.Uri.encode(postId)
                            )
                        ) {
                            popUpTo(FirstStepRoutes.StreetReviewFeed) { inclusive = false }
                            launchSingleTop = true
                        }
                    }
                )
            }
            composable(
                route = FirstStepRoutes.ReviewDetail,
                arguments = listOf(
                    navArgument("postId") { type = NavType.StringType }
                )
            ) { entry ->
                ReviewDetailScreen(
                    postId = entry.arguments?.getString("postId").orEmpty(),
                    viewModel = reviewViewModel
                )
            }
            composable(
                route = FirstStepRoutes.MarketplaceTaskDetail,
                arguments = listOf(
                    navArgument("taskId") { type = NavType.StringType }
                )
            ) { entry ->
                MarketplaceTaskAcceptScreen(
                    taskId = entry.arguments?.getString("taskId").orEmpty(),
                    viewModel = taskViewModel,
                    onOpenMyTasks = {
                        navController.navigate(FirstStepRoutes.MyTasks) {
                            launchSingleTop = true
                        }
                    }
                )
            }
            }
            GlobalLoadingErrorHost(
                isLoading = globalLoading,
                errorMessage = globalError,
                onDismissError = dismissGlobalError,
                modifier = Modifier.align(Alignment.TopCenter)
            )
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

