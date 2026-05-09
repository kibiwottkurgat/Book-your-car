package com.example.bookyourcar.ui.waitingscreen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay

@Composable
fun WaitingScreen(onDriverFound: () -> Unit, onCancelClick: () -> Unit) {
    LaunchedEffect(Unit) {
        delay(3000)
        onDriverFound()
    }
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        CircularProgressIndicator(modifier = Modifier.size(80.dp))
        Spacer(modifier = Modifier.height(32.dp))
        Text("Finding a driver...")
        Spacer(modifier = Modifier.height(48.dp))
        OutlinedButton(onClick = onCancelClick) { Text("Cancel Request") }
    }
}
