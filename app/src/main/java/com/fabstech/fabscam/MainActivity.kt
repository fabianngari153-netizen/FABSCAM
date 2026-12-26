
package com.fabstech.fabscam

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme(
                colorScheme = darkColorScheme()
            ) {
                FABSCAMDashboard()
            }
        }
    }
}

@Composable
fun FABSCAMDashboard() {

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFF101820)
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),

            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {

            Text(
                text = "FABSCAM",
                color = Color.White,
                fontSize = 30.sp
            )

            Text(
                text = "SMART CCTV SYSTEM",
                color = Color(0xFF00D4AA),
                fontSize = 13.sp
            )

            Spacer(modifier = Modifier.height(10.dp))

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Color(0xFF1C2935),
                        RoundedCornerShape(16.dp)
                    )
                    .padding(20.dp)
            ) {

                Text(
                    text = "CAMERA STATUS",
                    color = Color.LightGray
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "OFFLINE",
                    color = Color(0xFFFF6B6B),
                    fontSize = 24.sp
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Color(0xFF1C2935),
                        RoundedCornerShape(16.dp)
                    )
                    .padding(20.dp)
            ) {

                Text(
                    text = "CAMERA PREVIEW",
                    color = Color.White
                )

                Spacer(modifier = Modifier.height(30.dp))

                Text(
                    text = "No camera connected",
                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(30.dp))
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Color(0xFF1C2935),
                        RoundedCornerShape(16.dp)
                    )
                    .padding(20.dp)
            ) {

                Text(
                    text = "RECORDINGS",
                    color = Color.White
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "No recordings yet",
                    color = Color.Gray
                )
            }

            Button(
                onClick = {
                    // Camera functionality will be added later.
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("START CAMERA")
            }
        }
    }
}
