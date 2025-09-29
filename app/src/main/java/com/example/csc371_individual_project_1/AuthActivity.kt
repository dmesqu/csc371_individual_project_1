package com.example.csc371_individual_project_1

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class AuthActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { AuthScreen() }
    }

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    private fun AuthScreen() {
        MaterialTheme {
            Scaffold(topBar = { TopAppBar(title = { Text("Welcome") }) }) { pad ->
                Column(
                    Modifier
                        .padding(pad)
                        .padding(24.dp)
                        .fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("Choose an option:")
                    Button(
                        onClick = { startActivity(Intent(this@AuthActivity, LoginActivity::class.java)) },
                        modifier = Modifier.fillMaxWidth()
                    ) { Text("Log in") }

                    Button(
                        onClick = { startActivity(Intent(this@AuthActivity, RegisterActivity::class.java)) },
                        modifier = Modifier.fillMaxWidth()
                    ) { Text("Register") }
                }
            }
        }
    }
}