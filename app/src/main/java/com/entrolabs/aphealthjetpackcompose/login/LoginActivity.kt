package com.entrolabs.aphealthjetpackcompose.login

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.entrolabs.aphealthjetpackcompose.MainActivity
import com.entrolabs.aphealthjetpackcompose.login.ui.Login
import com.entrolabs.aphealthjetpackcompose.ui.theme.APHealthJetpackComposeTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class LoginActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            APHealthJetpackComposeTheme {
                Login {
                    finish()
                    startActivity(
                            Intent(
                                    this,
                                    MainActivity::class.java
                            )
                    )
                }
            }
        }
    }
}