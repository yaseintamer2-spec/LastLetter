package com.example.myapplication.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.model.Profile

@Composable
fun HomeScreen(profile: Profile, onPlayClick: () -> Unit) {
    val backgroundColor = Color(0xFF080C18)
    val accentColor = Color(0xFF00D4FF)
    val cardColor = Color(0xFF0D1728)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor)
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Header Row
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(50.dp)
                    .background(Color.Gray, RoundedCornerShape(25.dp))
            ) // Placeholder for Avatar

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = profile.username,
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
                Surface(
                    color = accentColor.copy(alpha = 0.15f),
                    shape = RoundedCornerShape(4.dp)
                ) {
                    Text(
                        text = "RANKED · Lv.1",
                        color = accentColor,
                        fontSize = 11.sp,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                    )
                }
            }

            Column(horizontalAlignment = Alignment.End) {
                CoinPill(amount = profile.coins, color = Color(0xFFFFD86B))
                Spacer(modifier = Modifier.height(4.dp))
                CoinPill(amount = profile.rp, color = accentColor)
            }
        }

        Spacer(modifier = Modifier.height(40.dp))

        // Title
        Text(
            text = "LAST",
            color = accentColor,
            fontSize = 52.sp,
            fontWeight = FontWeight.ExtraBold,
            letterSpacing = 8.sp
        )
        Text(
            text = "LETTER",
            color = Color.White,
            fontSize = 52.sp,
            fontWeight = FontWeight.ExtraBold,
            letterSpacing = 8.sp
        )

        Spacer(modifier = Modifier.height(40.dp))

        // Play Button
        Button(
            onClick = onPlayClick,
            colors = ButtonDefaults.buttonColors(containerColor = accentColor),
            modifier = Modifier
                .fillMaxWidth(0.7f)
                .height(60.dp),
            shape = RoundedCornerShape(30.dp)
        ) {
            Icon(Icons.Default.PlayArrow, contentDescription = null, tint = Color.Black)
            Spacer(modifier = Modifier.width(8.dp))
            Text("PLAY NOW", color = Color.Black, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
        }

        Spacer(modifier = Modifier.height(30.dp))

        // Quick Stats Row
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Modifier.spacedBy(8.dp)) {
            StatCard(label = "Wins", value = profile.wins.toString(), color = Color.Green, modifier = Modifier.weight(1f))
            StatCard(label = "RP", value = profile.rp.toString(), color = accentColor, modifier = Modifier.weight(1f))
            StatCard(label = "Coins", value = profile.coins.toString(), color = Color(0xFFFFD86B), modifier = Modifier.weight(1f))
        }
    }
}

@Composable
fun CoinPill(amount: Int, color: Color) {
    Surface(
        color = Color(0xFF0D1728),
        border = ButtonDefaults.outlinedButtonBorder,
        shape = RoundedCornerShape(8.dp)
    ) {
        Row(modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp), verticalAlignment = Alignment.CenterVertically) {
            Text(text = "🪙", fontSize = 12.sp)
            Spacer(modifier = Modifier.width(4.dp))
            Text(text = amount.toString(), color = color, fontWeight = FontWeight.Bold, fontSize = 12.sp)
        }
    }
}

@Composable
fun StatCard(label: String, value: String, color: Color, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier,
        color = Color(0xFF0D1728),
        shape = RoundedCornerShape(14.dp),
        border = ButtonDefaults.outlinedButtonBorder
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = value, color = color, fontWeight = FontWeight.Bold, fontSize = 17.sp)
            Text(text = label, color = Color.Gray, fontSize = 11.sp)
        }
    }
}
