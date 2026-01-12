package id.antasari.masjidconnect.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import id.antasari.masjidconnect.ui.splash.SplashScreen
import id.antasari.masjidconnect.ui.onboarding.OnboardingScreen
import id.antasari.masjidconnect.ui.auth.LoginScreen
import id.antasari.masjidconnect.ui.auth.RegisterScreen
import id.antasari.masjidconnect.ui.auth.ForgotPasswordScreen
import id.antasari.masjidconnect.ui.home.HomeScreen
import id.antasari.masjidconnect.ui.kajian.KajianListScreen
import id.antasari.masjidconnect.ui.kajian.KajianDetailScreen
import id.antasari.masjidconnect.ui.profile.ProfileScreen
import id.antasari.masjidconnect.ui.notification.NotificationsScreen
import id.antasari.masjidconnect.ui.admin.AdminDashboardScreen

@Composable
fun NavGraph(
    navController: NavHostController,
    isFirstLaunch: Boolean,
    onFirstLaunchCompleted: () -> Unit
) {
    NavHost(
        navController = navController,
        startDestination = if (isFirstLaunch)
            Screen.Splash.route
        else
            Screen.Login.route
    ) {

        /* ================= SPLASH & ONBOARDING ================= */

        composable(Screen.Splash.route) {
            SplashScreen(
                onNavigateToOnboarding = {
                    navController.navigate(Screen.Onboarding.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.Onboarding.route) {
            OnboardingScreen(
                onNavigateToLogin = {
                    onFirstLaunchCompleted()
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Onboarding.route) { inclusive = true }
                    }
                },
                onSkip = {
                    onFirstLaunchCompleted()
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Onboarding.route) { inclusive = true }
                    }
                }
            )
        }

        /* ================= AUTH ================= */

        composable(Screen.Login.route) {
            LoginScreen(
                onNavigateToRegister = {
                    navController.navigate(Screen.Register.route)
                },
                onNavigateToForgotPassword = {
                    navController.navigate(Screen.ForgotPassword.route)
                },
                onLoginSuccess = { isAdmin ->
                    if (isAdmin) {
                        navController.navigate(Screen.AdminDashboard.route) {
                            popUpTo(Screen.Login.route) { inclusive = true }
                        }
                    } else {
                        navController.navigate(Screen.Home.route) {
                            popUpTo(Screen.Login.route) { inclusive = true }
                        }
                    }
                }
            )
        }

        composable(Screen.Register.route) {
            RegisterScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToLogin = { navController.popBackStack() }
            )
        }

        composable(Screen.ForgotPassword.route) {
            ForgotPasswordScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }

        /* ================= USER ================= */

        composable(Screen.Home.route) {
            HomeScreen(navController = navController)
        }

        composable(Screen.KajianList.route) {
            KajianListScreen(
                onKajianClick = { kajianId ->
                    navController.navigate(
                        Screen.KajianDetail.createRoute(kajianId)
                    )
                }
            )
        }

        composable(
            route = Screen.KajianDetail.route,
            arguments = listOf(
                navArgument("kajianId") { type = NavType.StringType }
            )
        ) {
            KajianDetailScreen(
                onBack = { navController.popBackStack() }
            )
        }

        composable(Screen.Notifications.route) {
            NotificationsScreen()
        }

        composable(Screen.Profile.route) {
            ProfileScreen(
                onLogout = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Home.route) { inclusive = true }
                    }
                }
            )
        }

        /* ================= ADMIN ================= */

        composable(Screen.AdminDashboard.route) {
            AdminDashboardScreen(
                onLogout = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.AdminDashboard.route) { inclusive = true }
                    }
                }
            )
        }
    }
}
