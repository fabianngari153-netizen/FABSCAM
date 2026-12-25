
package com.fabstech.fabscam

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FABSCAMDashboard()
        }
    }
}

@Composable
fun FABSCAMDashboard() {
    val background = Color(0xFF10141C)
    val green = Color(0xFF22C55E)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(background)
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        Text(
            text = "FABSCAM",
            color = Color.White,
            fontSize = 28.sp
        )

        Text(
            text = "YOUR CAMERA. YOUR SERVER. YOUR CONTROL.",
            color = Color.Gray,
            fontSize = 11.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "CAMERA STATUS",
            color = Color.LightGray
        )

        Text(
            text = "● OFFLINE",
            color = Color.Red,
            fontSize = 20.sp
        )

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .background(Color(0xFF202938)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "CAMERA PREVIEW",
                color = Color.Gray
            )
        }

        Text(
            text = "RECORDING STORAGE",
            color = Color.White
        )

        Text(
            text = "No recordings yet",
            color = Color.Gray
        )

        Button(
            onClick = {},
            colors = ButtonDefaults.buttonColors(
                containerColor = green
            )
        ) {
            Text("START CAMERA")
        }
    }
}
