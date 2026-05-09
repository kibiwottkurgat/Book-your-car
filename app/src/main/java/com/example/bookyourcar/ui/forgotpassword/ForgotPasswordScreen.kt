package com.example.bookyourcar.ui.forgotpassword

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ForgotPasswordScreen(onBack: () -> Unit) {
    var email by remember { mutableStateOf("") }
    var isSubmitted by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Forgot Password", fontSize = 28.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(16.dp))
        
        if (!isSubmitted) {
            Text("Enter your email to receive a reset link", color = MaterialTheme.colorScheme.secondary)
            Spacer(modifier = Modifier.height(32.dp))
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Email Address") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(24.dp))
            Button(
                onClick = { isSubmitted = true },
                modifier = Modifier.fillMaxWidth().height(50.dp)
            ) {
                Text("Send Reset Link")
            }
        } else {
            Text("Reset link sent! Check your inbox.", color = MaterialTheme.colorScheme.primary)
            Spacer(modifier = Modifier.height(32.dp))
        }

        TextButton(onClick = onBack) {
            Text("Back to Login")
        }
    }
}
