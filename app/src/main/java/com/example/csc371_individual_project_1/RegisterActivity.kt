package com.example.csc371_individual_project_1

import android.app.DatePickerDialog
import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.util.Calendar
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll

class RegisterActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                val ctx = LocalContext.current
                var first by remember { mutableStateOf("") }
                var last by remember { mutableStateOf("") }
                var dob by remember { mutableStateOf("") }
                var email by remember { mutableStateOf("") }
                var password by remember { mutableStateOf("") }
                val valid = first.length in 3..30 &&
                        last.isNotBlank() &&
                        dob.isNotBlank() &&
                        Patterns.EMAIL_ADDRESS.matcher(email).matches() &&
                        password.length >= 6

                Scaffold(
                    topBar = {
                        TopAppBar(
                            title = { Text("Register") },
                            actions = {
                                TextButton(onClick = {
                                    startActivity(Intent(this@RegisterActivity, AuthActivity::class.java))
                                    finish()
                                }) { Text("Home") }
                            }
                        )
                    }
                ) { padding ->
                    Column(
                        modifier = Modifier
                            .padding(padding)
                            .padding(20.dp)
                            .fillMaxWidth()
                            .verticalScroll(rememberScrollState()),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        OutlinedTextField(
                            value = first,
                            onValueChange = { first = it },
                            label = { Text("First name") },
                            singleLine = true,
                            isError = first.isNotEmpty() && first.length !in 3..30,
                            modifier = Modifier.fillMaxWidth()
                        )
                        if (first.isNotEmpty() && first.length !in 3..30) {
                            Text(
                                text = "First name must be 3–30 characters.",
                                color = MaterialTheme.colorScheme.error,
                                style = MaterialTheme.typography.labelSmall
                            )
                        }
                        OutlinedTextField(
                            value = last,
                            onValueChange = { last = it },
                            label = { Text("Family name") },
                            singleLine = true,
                            isError = last.isNotEmpty() && last.isBlank(),
                            modifier = Modifier.fillMaxWidth()
                        )
                        if (last.isEmpty()) {
                            //show nothing unless user tries to submit
                        }
                        Box(modifier = Modifier.fillMaxWidth()) {
                            OutlinedTextField(
                                value = dob,
                                onValueChange = { },
                                label = { Text("Date of birth") },
                                singleLine = true,
                                readOnly = true,
                                isError = dob.isEmpty(),
                                modifier = Modifier.fillMaxWidth()
                            )
                            Box(
                                modifier = Modifier
                                    .matchParentSize()
                                    .clickable(
                                        indication = null,
                                        interactionSource = remember { MutableInteractionSource() }
                                    ) {
                                        val cal = Calendar.getInstance()
                                        DatePickerDialog(
                                            ctx,
                                            { _, y, m, d ->
                                                dob = "%02d/%02d/%04d".format(d, m + 1, y)
                                            },
                                            cal.get(Calendar.YEAR),
                                            cal.get(Calendar.MONTH),
                                            cal.get(Calendar.DAY_OF_MONTH)
                                        ).show()
                                    }
                            )
                        }
                        OutlinedTextField(
                            value = email,
                            onValueChange = { email = it },
                            label = { Text("Email") },
                            singleLine = true,
                            isError = email.isNotEmpty() && !Patterns.EMAIL_ADDRESS.matcher(email).matches(),
                            modifier = Modifier.fillMaxWidth()
                        )
                        if (email.isNotEmpty() && !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                            Text(
                                text = "Invalid email format.",
                                color = MaterialTheme.colorScheme.error,
                                style = MaterialTheme.typography.labelSmall
                            )
                        }
                        OutlinedTextField(
                            value = password,
                            onValueChange = { password = it },
                            label = { Text("Password (min 6)") },
                            singleLine = true,
                            visualTransformation = PasswordVisualTransformation(),
                            isError = password.isNotEmpty() && password.length < 6,
                            modifier = Modifier.fillMaxWidth()
                        )
                        if (password.isNotEmpty() && password.length < 6) {
                            Text(
                                text = "Password must be at least 6 characters.",
                                color = MaterialTheme.colorScheme.error,
                                style = MaterialTheme.typography.labelSmall
                            )
                        }
                        Button(
                            onClick = {
                                if (valid) {
                                    CoroutineScope(Dispatchers.IO).launch {
                                        saveUser(
                                            ctx = ctx,
                                            first = first,
                                            last = last,
                                            dob = dob,
                                            email = email,
                                            pass = password
                                        )
                                    }
                                    Toast.makeText(ctx, "Account created! Please log in.", Toast.LENGTH_SHORT).show()
                                    ctx.startActivity(Intent(ctx, AuthActivity::class.java))
                                } else {
                                    Toast.makeText(ctx, "Please correct the highlighted fields.", Toast.LENGTH_SHORT).show()
                                }
                            },
                            enabled = valid,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Create account")
                        }
                        Spacer(Modifier.height(8.dp))
                        TextButton(
                            onClick = {
                                startActivity(Intent(ctx, LoginActivity::class.java))
                                finish()
                            }
                        ) { Text("Already have an account? Log in") }
                    }
                }
            }
        }
    }
}