package com.example.bookyourcar.ui.Driverfound

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun DriverFoundScreen(onArrived: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Driver Found!", fontSize = 28.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(24.dp))
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(24.dp)) {
                Text("Driver: MELLY", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Text("Plate: KDX 123X")
                Text("car:MERCEDES C200")
            }
        }
        Spacer(modifier = Modifier.height(48.dp))
        Button(onClick = onArrived, modifier = Modifier.fillMaxWidth().height(56.dp)) { 
            Text("I'm in the car") 
        }
    }
}
