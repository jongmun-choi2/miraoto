package com.illuminarean.miraoto

import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.illuminarean.miraoto.view.CheckEmailVerificationScreen
import com.illuminarean.miraoto.view.LoginScreen
import com.illuminarean.miraoto.view.LoginSuccessScreen
import com.illuminarean.miraoto.view.SendEmailScreen
import com.illuminarean.miraoto.view.SetPasswordScreen
import com.illuminarean.miraoto.view.SetUserInfoScreen
import com.illuminarean.miraoto.view.SplashScreen
import com.illuminarean.miraoto.viewmodel.ResetPasswordEvents
import com.illuminarean.miraoto.viewmodel.ResetPasswordViewModel

@Composable
fun LoginNavHost(
    moveMainScreen: () -> Unit,
    appFinish: () -> Unit,
    navController: NavHostController = rememberNavController(),
    startDestination: String = LoginScreen.Splash.route
) {
    // 이메일 회원가입, 비밀번호 재설정 시 이메일 확인하는 화면의 구성이 유사하여 "isSignUp"으로 분기처리하여 화면 구성
    var isSignUp: Boolean = true

    NavHost(navController = navController, startDestination = startDestination) {
        composable(LoginScreen.Splash.route) {
            SplashScreen {
                navController.navigate(LoginScreen.Login.route) {
                    launchSingleTop = true
                    popUpTo(LoginScreen.Splash.route) { inclusive = true }
                }
            }
        }
        composable(LoginScreen.Login.route) {
            LoginScreen(
                onClickSignUp = {
                    isSignUp = true
                    navController.navigate(LoginScreen.SendEmail.route) {
                        launchSingleTop = true
                    }
                },
                onClickResetPassword = {
                    isSignUp = false
                    navController.navigate(LoginScreen.SendEmail.route) {
                        launchSingleTop = true
                    }
                },
                moveMainScreen = {
                    moveMainScreen()
                },
                appFinish = {
                    appFinish()
                }
            )
        }
        composable(
            route = LoginScreen.SendEmail.route,
            enterTransition = {
                slideInHorizontally(
                    initialOffsetX = { it }
                )
            },
            popEnterTransition = {
                fadeIn(animationSpec = tween(200))
            },
            popExitTransition = {
                slideOutHorizontally(
                    targetOffsetX = { it }
                )
            }
        ) {

            val viewModel = hiltViewModel<ResetPasswordViewModel>()
            val email = viewModel.email.collectAsStateWithLifecycle()
            val emailState = viewModel.emailState.collectAsStateWithLifecycle()
            val resetPasswordEvents = viewModel.resetPasswordEvents.collectAsStateWithLifecycle(ResetPasswordEvents.Init)

            SendEmailScreen(
                isSignUp = isSignUp,
                email = email.value,
                emailState = emailState.value,
                resetPasswordEvents = resetPasswordEvents.value,
                setEmail = { newEmail ->
                    viewModel.setResetPasswordEvents(ResetPasswordEvents.Init)
                    viewModel.setEmail(newEmail)
                    viewModel.setEmailState(newEmail)
                },
                onClickBackButton = {
                    navController.navigate(LoginScreen.Login.route) {
                        launchSingleTop = true
                        popUpTo(LoginScreen.Login.route) { inclusive = false }
                    }
                },
                onClickSendEmailButton = {
                    if (isSignUp) viewModel.sendEmailToSignUp {
                        navController.navigate(LoginScreen.CheckEmailVerification.route) {
                            launchSingleTop = true
                        }
                    } else viewModel.checkResetEmail {
                        navController.navigate(LoginScreen.CheckEmailVerification.route) {
                            launchSingleTop = true
                        }
                    }
                },
                onClickAlert = {
                    viewModel.setResetPasswordEvents(ResetPasswordEvents.Init)
                }
            )
        }
        composable(
            route = LoginScreen.CheckEmailVerification.route,
            enterTransition = {
                slideInHorizontally(
                    initialOffsetX = { it }
                )
            },
            popEnterTransition = {
                fadeIn(animationSpec = tween(200))
            },
            popExitTransition = {
                slideOutHorizontally(
                    targetOffsetX = { it }
                )
            }
        ) { backStackEntry ->
            val parentEntry = remember(backStackEntry) {
                navController.getBackStackEntry(LoginScreen.SendEmail.route)
            }
            val viewModel = hiltViewModel<ResetPasswordViewModel>(parentEntry)
            val email = viewModel.email.collectAsStateWithLifecycle()
            val events =
                viewModel.resetPasswordEvents.collectAsStateWithLifecycle(ResetPasswordEvents.Init)

            when (events.value) {
                ResetPasswordEvents.ResetEmailVerification -> viewModel.resetEmailVerification()
                else -> {}
            }

            CheckEmailVerificationScreen(
                isSignUp = isSignUp,
                email = email.value,
                events = events.value,
                checkResetEmail = {
                    if (isSignUp) viewModel.sendEmailToSignUp {
                        viewModel.setResetPasswordEvents(ResetPasswordEvents.SendEmail)
                    } else viewModel.checkResetEmail {
                        viewModel.setResetPasswordEvents(ResetPasswordEvents.SendEmail)
                    }
                },
                confirmResetEmail = {
                    if (isSignUp) viewModel.confirmEmailToSignUp {
                        navController.navigate(LoginScreen.SetPassword.route) {
                            launchSingleTop = true
                        }
                    } else viewModel.confirmResetEmail {
                        navController.navigate(LoginScreen.SetPassword.route) {
                            launchSingleTop = true
                        }
                    }
                },
                onClickBackButton = {
                    viewModel.setResetPasswordEvents(ResetPasswordEvents.ClickClose)
                },
                onClickClose = {
                    navController.navigate(LoginScreen.Login.route) {
                        launchSingleTop = true
                        popUpTo(LoginScreen.Login.route) { inclusive = false }
                    }
                },
                onClickAlert = { viewModel.setResetPasswordEvents(it) }
            )
        }
        composable(
            route = LoginScreen.SetPassword.route,
            enterTransition = {
                slideInHorizontally(
                    initialOffsetX = { it }
                )
            },
            popEnterTransition = {
                fadeIn(animationSpec = tween(200))
            },
            popExitTransition = {
                slideOutHorizontally(
                    targetOffsetX = { it }
                )
            }
        ) { backStackEntry ->
            val parentEntry = remember(backStackEntry) {
                navController.getBackStackEntry(LoginScreen.SendEmail.route)
            }
            val viewModel = hiltViewModel<ResetPasswordViewModel>(parentEntry)
            val password = viewModel.password.collectAsStateWithLifecycle()
            val passwordStates = viewModel.passwordState.collectAsStateWithLifecycle()
            val events =
                viewModel.resetPasswordEvents.collectAsStateWithLifecycle(ResetPasswordEvents.Init)

            when (events.value) {
                ResetPasswordEvents.ResetEmailVerification -> viewModel.resetEmailVerification()
                else -> {}
            }

            SetPasswordScreen(
                isSignUp = isSignUp,
                password = password.value,
                passwordStates = passwordStates.value,
                setPassword = viewModel::setPassword,
                events = events.value,
                onClickBackButton = {
                    viewModel.setResetPasswordEvents(ResetPasswordEvents.ClickClose)
                },
                onClickClose = {
                    navController.navigate(LoginScreen.Login.route) {
                        launchSingleTop = true
                        popUpTo(LoginScreen.Login.route) { inclusive = false }
                    }
                },
                onClickSetPassword = {
                    if (isSignUp) {
                        navController.navigate(LoginScreen.SetUserInfo.route) {
                            launchSingleTop = true
                        }
                    } else {
                        viewModel.setNewPassword {
                            navController.navigate(LoginScreen.LoginSuccess.route) {
                                launchSingleTop = true
                            }
                        }
                    }
                },
                onClickAlert = viewModel::setResetPasswordEvents
            )
        }
        composable(route = LoginScreen.SetUserInfo.route,
            enterTransition = {
                slideInHorizontally(
                    initialOffsetX = { it }
                )
            },
            popEnterTransition = {
                fadeIn(animationSpec = tween(200))
            },
            popExitTransition = {
                slideOutHorizontally(
                    targetOffsetX = { 1000 }
                )
            }
        ) { backStackEntry ->
            val parentEntry = remember(backStackEntry) {
                navController.getBackStackEntry(LoginScreen.SendEmail.route)
            }
            val viewModel = hiltViewModel<ResetPasswordViewModel>(parentEntry)
            val name = viewModel.name.collectAsStateWithLifecycle()
            val dateOfBirth = viewModel.dateOfBirth.collectAsStateWithLifecycle()
            val userInfoState = viewModel.userInfoState.collectAsStateWithLifecycle()
            val fullAgreement = viewModel.fullAgreement.collectAsStateWithLifecycle()
            val policeConsents = viewModel.policeConsents.collectAsStateWithLifecycle()

            SetUserInfoScreen(
                name = name.value,
                dateOfBirth = dateOfBirth.value,
                userInfoState = userInfoState.value,
                fullAgreement = fullAgreement.value,
                policeConsents = policeConsents.value,
                onClickBackButton = {
                    navController.navigate(LoginScreen.SetPassword.route) {
                        launchSingleTop = true
                        popUpTo(LoginScreen.SetPassword.route) { inclusive = false }
                    }
                },
                onClickFullAgreement = viewModel::setFullAgreement,
                onClickPoliceConsent = viewModel::setPoliceConsent,
                setName = viewModel::setName,
                setDateOfBirth = viewModel::setDateOfBirth,
                onClickBottomSheetAgree = viewModel::agreePoliceConsent,
                onClickSignUp = {
                    viewModel.signUp {
                        navController.navigate(LoginScreen.LoginSuccess.route) {
                            launchSingleTop = true
                        }
                    }
                }
            )
        }
        composable(route = LoginScreen.LoginSuccess.route,
            enterTransition = {
                slideInHorizontally(
                    initialOffsetX = { it }
                )
            },
            popEnterTransition = {
                fadeIn(animationSpec = tween(200))
            },
            popExitTransition = {
                slideOutHorizontally(
                    targetOffsetX = { 1000 }
                )
            }
        ) {
            LoginSuccessScreen(
                isSignUp = isSignUp,
                onClickButton = {
                    navController.navigate(LoginScreen.Login.route) {
                        launchSingleTop = true
                        popUpTo(LoginScreen.Login.route) { inclusive = false }
                    }
                }
            )
        }
    }
}

sealed class LoginScreen(val route: String) {
    data object Splash : LoginScreen("splash")
    data object Login : LoginScreen("login")
    data object SendEmail : LoginScreen("sendEmail")
    data object CheckEmailVerification : LoginScreen("checkEmailVerification")
    data object SetPassword : LoginScreen("setPassword")
    data object SetUserInfo : LoginScreen("setUserInfo")
    data object LoginSuccess : LoginScreen("loginSuccess")
}