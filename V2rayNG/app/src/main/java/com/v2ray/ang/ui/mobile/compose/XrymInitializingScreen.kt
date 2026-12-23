package com.v2ray.ang.ui.mobile.compose

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.v2ray.ang.R

@Composable
fun XrymInitializingScreen() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(
                        Color(0xFF0B111B),
                        Color(0xFF101D2D),
                        Color(0xFF0B111B)
                    )
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .size(144.dp)
                    .background(Color(0xFF172A3D), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(R.drawable.xrym_launcher_foreground),
                    contentDescription = "XRYM",
                    modifier = Modifier.size(108.dp)
                )
            }

            Spacer(Modifier.height(30.dp))

            Text(
                text = "XRYM",
                color = Color(0xFFF4F8FF),
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 5.sp
            )

            Spacer(Modifier.height(8.dp))

            Text(
                text = "SECURE TUNNEL CLIENT",
                color = Color(0xFF8BA6BA),
                fontSize = 10.sp,
                letterSpacing = 2.2.sp,
                fontWeight = FontWeight.Medium
            )

            Spacer(Modifier.height(42.dp))

            CircularProgressIndicator(
                modifier = Modifier.size(26.dp),
                color = Color(0xFF55E6D0),
                trackColor = Color(0xFF294052),
                strokeWidth = 2.5.dp
            )

            Spacer(Modifier.height(16.dp))

            Text(
                text = "Initializing...",
                color = Color(0xFFD7E5EF),
                fontSize = 14.sp,
                letterSpacing = 0.8.sp
            )
        }
    }
}
