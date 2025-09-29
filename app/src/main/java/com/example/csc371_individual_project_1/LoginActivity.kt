package com.example.csc371_individual_project_1

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp

class LoginActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                val ctx = LocalContext.current
                var storedEmail by remember { mutableStateOf("") }
                var storedPass by remember { mutableStateOf("") }
                var storedName by remember { mutableStateOf("") }

                //load saved user data from user store
                LaunchedEffect(Unit) {
                    val user = loadUser(ctx)
                    storedEmail = user["email"] ?: ""
                    storedPass = user["pass"] ?: ""
                    storedName = user["first"] ?: ""
                }

                var email by remember { mutableStateOf("") }
                var password by remember { mutableStateOf("") }
                val enabled = email.isNotBlank() && password.isNotBlank()

                Scaffold(
                    topBar = {
                        TopAppBar(
                            title = { Text("Log in") },
                            actions = {
                                TextButton(onClick = {
                                    startActivity(Intent(ctx, AuthActivity::class.java))
                                    finish()
                                }) { Text("Home") }
                            }
                        )
                    }
                ) { padding ->
                    Column(
                        Modifier
                            .padding(padding)
                            .padding(20.dp)
                            .fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        OutlinedTextField(
                            value = email,
                            onValueChange = { email = it },
                            label = { Text("Email") },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth()
                        )
                        OutlinedTextField(
                            value = password,
                            onValueChange = { password = it },
                            label = { Text("Password") },
                            singleLine = true,
                            visualTransformation = PasswordVisualTransformation(),
                            modifier = Modifier.fillMaxWidth()
                        )
                        Button(
                            onClick = {
                                when {
                                    storedEmail.isBlank() ->
                                        Toast.makeText(ctx, "No user found. Please register first.", Toast.LENGTH_SHORT).show()
                                    email != storedEmail ->
                                        Toast.makeText(ctx, "No account with that email.", Toast.LENGTH_SHORT).show()
                                    password != storedPass ->
                                        Toast.makeText(ctx, "Incorrect password.", Toast.LENGTH_SHORT).show()
                                    else ->
                                        Toast.makeText(ctx, "Welcome $storedName!", Toast.LENGTH_SHORT).show().also { finish() }
                                }
                            },
                            enabled = enabled,
                            modifier = Modifier.fillMaxWidth()
                        ) { Text("Log in") }
                        Spacer(Modifier.height(8.dp))
                        TextButton(
                            onClick = {
                                startActivity(Intent(ctx, RegisterActivity::class.java))
                                finish()
                            }
                        ) {
                            Text("Don’t have an account? Register")
                        }
                    }
                }
            }
        }
    }
}