package com.example.bookyourcar.ui.Driverride

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun DriverRidingScreen(onFinishRide: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Trip Started", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Text("Heading to destination...", color = MaterialTheme.colorScheme.secondary)
        
        Spacer(modifier = Modifier.height(48.dp))
        
        CircularProgressIndicator(modifier = Modifier.size(64.dp))

        Spacer(modifier = Modifier.height(48.dp))

        Button(
            onClick = onFinishRide,
            modifier = Modifier.fillMaxWidth().height(56.dp)
        ) {
            Text("Arrived & Finish Trip")
        }
    }
}
