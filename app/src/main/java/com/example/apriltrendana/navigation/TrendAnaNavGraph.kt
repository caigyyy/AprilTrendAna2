package com.example.apriltrendana.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavBackStackEntry
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.navigation
import androidx.navigation.compose.rememberNavController
import com.example.apriltrendana.TrendAnaApplication
import com.example.apriltrendana.ui.components.BottomTab
import com.example.apriltrendana.ui.components.TrendAnaBottomBar
import com.example.apriltrendana.ui.screens.AnalyseScreen
import com.example.apriltrendana.ui.screens.CommentsScreen
import com.example.apriltrendana.ui.screens.HistoryScreen
import com.example.apriltrendana.ui.screens.InvalidUrlScreen
import com.example.apriltrendana.ui.screens.LoginScreen
import com.example.apriltrendana.ui.screens.ProfileScreen
import com.example.apriltrendana.ui.screens.ResultsScreen
import com.example.apriltrendana.ui.screens.SettingsScreen
import com.example.apriltrendana.ui.screens.SignUpScreen
import com.example.apriltrendana.ui.screens.SplashScreen
import com.example.apriltrendana.ui.screens.WelcomeScreen
import com.example.apriltrendana.viewmodel.AnalyseNavigationEvent
import com.example.apriltrendana.viewmodel.AnalyseViewModel
import com.example.apriltrendana.viewmodel.AppViewModelFactory
import com.example.apriltrendana.viewmodel.AuthLoginViewModel
import com.example.apriltrendana.viewmodel.AuthSignUpViewModel
import com.example.apriltrendana.viewmodel.CommentsViewModel
import com.example.apriltrendana.viewmodel.HistoryViewModel
import com.example.apriltrendana.viewmodel.ProfileViewModel
import com.example.apriltrendana.viewmodel.ResultsViewModel
import com.example.apriltrendana.viewmodel.SettingsViewModel
import com.example.apriltrendana.viewmodel.SplashDestination
import com.example.apriltrendana.viewmodel.SplashViewModel
import com.example.apriltrendana.viewmodel.WelcomeViewModel
import kotlinx.coroutines.launch

@Composable
fun rememberViewModelFactory(): AppViewModelFactory {
    val app = LocalContext.current.applicationContext as TrendAnaApplication
    return remember { app.container.viewModelFactory }
}

@Composable
fun TrendAnaNavHost(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    val factory = rememberViewModelFactory()

    NavHost(
        navController = navController,
        startDestination = TrendAnaRoutes.SPLASH,
        modifier = modifier,
    ) {
        composable(TrendAnaRoutes.SPLASH) {
            val vm: SplashViewModel = viewModel(factory = factory)
            SplashScreen(
                viewModel = vm,
                onNavigate = { dest ->
                    when (dest) {
                        SplashDestination.Welcome -> navController.navigate(TrendAnaRoutes.WELCOME) {
                            popUpTo(TrendAnaRoutes.SPLASH) { inclusive = true }
                        }

                        SplashDestination.Main -> navController.navigate(TrendAnaRoutes.MAIN) {
                            popUpTo(TrendAnaRoutes.SPLASH) { inclusive = true }
                        }
                    }
                },
            )
        }

        composable(TrendAnaRoutes.WELCOME) {
            val vm: WelcomeViewModel = viewModel(factory = factory)
            WelcomeScreen(
                onLogIn = { navController.navigate(TrendAnaRoutes.LOGIN) },
                onSignUp = { navController.navigate(TrendAnaRoutes.SIGNUP) },
                onGuest = {
                    vm.continueAsGuest {
                        navController.navigate(TrendAnaRoutes.MAIN) {
                            popUpTo(TrendAnaRoutes.WELCOME) { inclusive = true }
                        }
                    }
                },
            )
        }

        composable(TrendAnaRoutes.LOGIN) {
            val vm: AuthLoginViewModel = viewModel(factory = factory)
            LoginScreen(
                viewModel = vm,
                onClose = { navController.popBackStack() },
                onGoSignUp = {
                    navController.navigate(TrendAnaRoutes.SIGNUP) {
                        popUpTo(TrendAnaRoutes.LOGIN) { inclusive = true }
                    }
                },
                onSuccess = {
                    navController.navigate(TrendAnaRoutes.MAIN) {
                        popUpTo(TrendAnaRoutes.WELCOME) { inclusive = true }
                    }
                },
            )
        }

        composable(TrendAnaRoutes.SIGNUP) {
            val vm: AuthSignUpViewModel = viewModel(factory = factory)
            SignUpScreen(
                viewModel = vm,
                onClose = { navController.popBackStack() },
                onGoLogin = {
                    navController.navigate(TrendAnaRoutes.LOGIN) {
                        popUpTo(TrendAnaRoutes.SIGNUP) { inclusive = true }
                    }
                },
                onSuccess = {
                    navController.navigate(TrendAnaRoutes.MAIN) {
                        popUpTo(TrendAnaRoutes.WELCOME) { inclusive = true }
                    }
                },
            )
        }

        composable(TrendAnaRoutes.MAIN) {
            MainShell(
                factory = factory,
                onLogout = {
                    navController.navigate(TrendAnaRoutes.WELCOME) {
                        popUpTo(TrendAnaRoutes.MAIN) { inclusive = true }
                    }
                },
            )
        }
    }
}

@Composable
private fun MainShell(
    factory: AppViewModelFactory,
    onLogout: () -> Unit,
) {
    val innerNav = rememberNavController()
    val snackbar = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    val navBackStackEntry by innerNav.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    val selectedTab = when (currentRoute) {
        TrendAnaRoutes.HISTORY -> BottomTab.History
        TrendAnaRoutes.SETTINGS -> BottomTab.Settings
        TrendAnaRoutes.PROFILE -> BottomTab.Profile
        else -> BottomTab.Home
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbar) },
        bottomBar = {
            TrendAnaBottomBar(
                selected = selectedTab,
                onSelect = { tab ->
                    innerNav.navigate(tab.route) {
                        popUpTo(innerNav.graph.findStartDestination().id) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
            )
        },
    ) { padding ->
        NavHost(
            navController = innerNav,
            startDestination = TrendAnaRoutes.HOME_GRAPH,
            modifier = Modifier.padding(padding),
        ) {
            navigation(
                route = TrendAnaRoutes.HOME_GRAPH,
                startDestination = TrendAnaRoutes.ANALYSE,
            ) {
                composable(TrendAnaRoutes.ANALYSE) { backStackEntry: NavBackStackEntry ->
                    val homeEntry = remember(backStackEntry) {
                        innerNav.getBackStackEntry(TrendAnaRoutes.HOME_GRAPH)
                    }
                    val vm: AnalyseViewModel = viewModel(homeEntry, factory = factory)
                    AnalyseScreen(
                        viewModel = vm,
                        onNavigate = { event ->
                            when (event) {
                                AnalyseNavigationEvent.Results ->
                                    innerNav.navigate(TrendAnaRoutes.RESULTS)

                                AnalyseNavigationEvent.InvalidUrl ->
                                    innerNav.navigate(TrendAnaRoutes.INVALID_URL)
                            }
                        },
                    )
                }

                composable(TrendAnaRoutes.INVALID_URL) { backStackEntry: NavBackStackEntry ->
                    val homeEntry = remember(backStackEntry) {
                        innerNav.getBackStackEntry(TrendAnaRoutes.HOME_GRAPH)
                    }
                    val vm: AnalyseViewModel = viewModel(homeEntry, factory = factory)
                    InvalidUrlScreen(
                        onTryAgain = {
                            vm.resetProgressForRetry()
                            innerNav.popBackStack(TrendAnaRoutes.ANALYSE, inclusive = false)
                        },
                    )
                }

                composable(TrendAnaRoutes.RESULTS) { backStackEntry: NavBackStackEntry ->
                    val homeEntry = remember(backStackEntry) {
                        innerNav.getBackStackEntry(TrendAnaRoutes.HOME_GRAPH)
                    }
                    val vm: ResultsViewModel = viewModel(homeEntry, factory = factory)
                    ResultsScreen(
                        viewModel = vm,
                        onOpenComments = { innerNav.navigate(TrendAnaRoutes.COMMENTS) },
                    )
                }

                composable(TrendAnaRoutes.COMMENTS) { backStackEntry: NavBackStackEntry ->
                    val homeEntry = remember(backStackEntry) {
                        innerNav.getBackStackEntry(TrendAnaRoutes.HOME_GRAPH)
                    }
                    val resultsVm: ResultsViewModel = viewModel(homeEntry, factory = factory)
                    val commentsVm: CommentsViewModel = viewModel(homeEntry, factory = factory)
                    CommentsScreen(
                        resultsViewModel = resultsVm,
                        commentsViewModel = commentsVm,
                    )
                }
            }

            composable(TrendAnaRoutes.HISTORY) {
                val vm: HistoryViewModel = viewModel(factory = factory)
                HistoryScreen(viewModel = vm)
            }

            composable(TrendAnaRoutes.SETTINGS) {
                val vm: SettingsViewModel = viewModel(factory = factory)
                SettingsScreen(
                    viewModel = vm,
                    onLogout = onLogout,
                )
            }

            composable(TrendAnaRoutes.PROFILE) {
                val vm: ProfileViewModel = viewModel(factory = factory)
                ProfileScreen(
                    viewModel = vm,
                    onAccountAction = { message ->
                        scope.launch { snackbar.showSnackbar(message) }
                    },
                )
            }
        }
    }
}
