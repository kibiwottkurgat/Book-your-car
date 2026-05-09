package com.example.bookyourcar

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.example.bookyourcar.ui.Driverfound.DriverFoundScreen
import com.example.bookyourcar.ui.Driverride.DriverRidingScreen
import com.example.bookyourcar.ui.Loginscreen.LoginScreen
import com.example.bookyourcar.ui.Ridefinish.RideFinishedScreen
import com.example.bookyourcar.ui.bookingscreen.BookingScreen
import com.example.bookyourcar.ui.driversHomescreen.DriverHomeScreen
import com.example.bookyourcar.ui.forgotpassword.ForgotPasswordScreen
import com.example.bookyourcar.ui.roleselection.RoleSelectionScreen
import com.example.bookyourcar.ui.signup.SignupScreen
import com.example.bookyourcar.ui.splashscreen.SplashScreen
import com.example.bookyourcar.ui.theme.BookYourCarTheme
import com.example.bookyourcar.ui.waitingscreen.WaitingScreen

/**
 * The Main Entry Point of the App.
 * It manages the navigation between different screens.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BookYourCarTheme {
                // We start with the Splash Screen
                var screenToShow by remember { mutableStateOf("splash") }
                // We track if the user is a Rider or a Driver
                var currentRole by remember { mutableStateOf("Rider") }

                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    when (screenToShow) {
                        // 1. Splash Screen - Shows the logo briefly
                        "splash" -> SplashScreen(
                            onFinished = { screenToShow = "role_selection" }
                        )
                        
                        // 2. Role Selection - Choose Rider or Driver
                        "role_selection" -> RoleSelectionScreen(
                            onRiderSelected = {
                                currentRole = "Rider"
                                screenToShow = "login"
                            },
                            onDriverSelected = {
                                currentRole = "Driver"
                                screenToShow = "login"
                            }
                        )

                        // 3. Login Screen - Shared for both roles
                        "login" -> LoginScreen(
                            role = currentRole,
                            onLoginClick = {
                                screenToShow =
                                    if (currentRole == "Rider") "booking" else "driver_home"
                            },
                            onGoToSignup = { screenToShow = "signup" },
                            onForgotPassword = { screenToShow = "forgot_password" },
                            onBack = { screenToShow = "role_selection" }
                        )

                        // 4. Signup Screen - Shared for both roles
                        "signup" -> SignupScreen(
                            role = currentRole,
                            onSignupClick = {
                                screenToShow =
                                    if (currentRole == "Rider") "booking" else "driver_home"
                            },
                            onGoToLogin = { screenToShow = "login" }
                        )

                        // 5. Forgot Password Screen
                        "forgot_password" -> ForgotPasswordScreen(
                            onBack = { screenToShow = "login" }
                        )

                        // --- Rider Screens ---
                        
                        // 6. Booking Screen - Rider types where to go
                        "booking" -> BookingScreen(
                            onBookClick = { screenToShow = "waiting" },
                            onLogout = { screenToShow = "role_selection" }
                        )

                        // 7. Waiting Screen - Simulates finding a driver
                        "waiting" -> WaitingScreen(
                            onDriverFound = { screenToShow = "driver_found" },
                            onCancelClick = { screenToShow = "booking" }
                        )

                        // 8. Driver Found Screen - Shows driver info to rider
                        "driver_found" -> DriverFoundScreen(
                            onArrived = { screenToShow = "finished" }
                        )

                        // 9. Finished Screen - Ride ends
                        "finished" -> RideFinishedScreen(
                            onDoneClick = { screenToShow = "booking" }
                        )

                        // --- Driver Screens ---

                        // 10. Driver Dashboard - Sees ride requests
                        "driver_home" -> DriverHomeScreen(
                            onAcceptRide = { screenToShow = "driver_riding" },
                            onLogout = { screenToShow = "role_selection" }
                        )

                        // 11. Driver Progress - While driving the rider
                        "driver_riding" -> DriverRidingScreen(
                            onFinishRide = { screenToShow = "driver_home" }
                        )
                    }
                }
            }
        }
    }
}
