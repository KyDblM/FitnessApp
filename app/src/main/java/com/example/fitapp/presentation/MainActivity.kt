package com.example.fitapp.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.fitapp.presentation.screens.AuthScreen
import com.example.fitapp.presentation.theme.FitAppTheme
import dagger.hilt.android.AndroidEntryPoint
import kotlin.getValue

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    private val viewModel: ViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContent {
            FitAppTheme {
                Scaffold { innerPadding ->
                    AuthScreen(
                        modifier = Modifier
                            .padding(innerPadding),
                        isSignInClicked = { email, password ->
                            viewModel.emailSignIn(
                                email = email,
                                password = password
                            )
                        },
                        isSignUpClicked = { email, password ->
                            viewModel.emailSignUp(
                                email = email,
                                password = password
                            )
                        }
                    )
                }
            }
        }
    }
}