package com.example.myapplication.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.R
import kotlinx.coroutines.delay

@Composable
fun IntroScreen(onFinished: () -> Unit) {
    val backgroundColor = Color(0xFF070B14)
    val accentColor = Color(0xFF00D4FF)

    // Animation States
    val logoScale = remember { Animatable(0.5f) }
    val logoAlpha = remember { Animatable(0f) }
    val textAlpha = remember { Animatable(0f) }
    val textScale = remember { Animatable(1.5f) }
    val blurValue = remember { Animatable(20f) }

    val infiniteTransition = rememberInfiniteTransition(label = "glow")
    val glowIntensity by infiniteTransition.animateFloat(
        initialValue = 0.5f,
        targetValue = 1.0f,
        animationSpec = infiniteRepeatable(
            animation = tween(1200),
            repeatMode = RepeatMode.Reverse
        ),
        label = "glow"
    )

    LaunchedEffect(Unit) {
        // Step 1: Cinematic Reveal
        delay(300)
        launch {
            logoAlpha.animateTo(1f, tween(1000, easing = EaseInOutQuart))
        }
        logoScale.animateTo(1.1f, tween(1500, easing = EaseOutBack))
        
        // Step 2: Focus / Sharpness
        blurValue.animateTo(0f, tween(800))
        
        // Step 3: Text Slam
        delay(400)
        launch {
            textAlpha.animateTo(1f, tween(400))
        }
        textScale.animateTo(1f, spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessLow))
        
        // Step 4: Hold and Fade Out
        delay(2000)
        logoAlpha.animateTo(0f, tween(600))
        textAlpha.animateTo(0f, tween(600))
        
        delay(200)
        onFinished()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            // Animated Logo
            Image(
                painter = painterResource(id = R.drawable.logo),
                contentDescription = null,
                modifier = Modifier
                    .size(180.dp)
                    .scale(logoScale.value)
                    .alpha(logoAlpha.value)
                    .blur(blurValue.value.dp)
            )
            
            Spacer(modifier = Modifier.height(24.dp))

            // Animated Title
            Row(
                modifier = Modifier
                    .alpha(textAlpha.value)
                    .scale(textScale.value)
            ) {
                Text(
                    text = "LAST",
                    color = accentColor.copy(alpha = glowIntensity),
                    fontSize = 42.sp,
                    fontWeight = FontWeight.Black,
                    letterSpacing = 12.sp
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = "LETTER",
                    color = Color.White,
                    fontSize = 42.sp,
                    fontWeight = FontWeight.Black,
                    letterSpacing = 12.sp
                )
            }
            
            Text(
                text = "C O N N E C T I N G . . .",
                color = accentColor.copy(alpha = 0.3f),
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 60.dp).alpha(textAlpha.value)
            )
        }
    }
}
