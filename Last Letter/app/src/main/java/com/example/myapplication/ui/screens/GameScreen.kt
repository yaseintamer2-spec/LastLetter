package com.example.myapplication.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleCornerShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.model.MatchState
import com.example.myapplication.model.Player

@Composable
fun GameScreen(
    matchState: MatchState,
    myUserId: String,
    onSendMessage: (String) -> Unit
) {
    val backgroundColor = Color(0xFF070B14)
    val accentColor = Color(0xFF00D4FF)
    val dangerColor = Color(0xFFEF4444)

    var inputText by remember { mutableStateOf("") }
    val me = matchState.players.find { it.userId == myUserId }
    val isMyTurn = matchState.players.getOrNull(matchState.currentPlayerIndex)?.userId == myUserId

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor)
            .padding(16.dp)
    ) {
        // Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text("LAST LETTER", color = accentColor, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
                Text(
                    "${matchState.mode.uppercase()} · ${if (matchState.ranked) "RANKED" else "CASUAL"}",
                    color = Color.Gray,
                    fontSize = 10.sp
                )
            }
            
            // Timer Badge
            Surface(
                color = accentColor.copy(alpha = 0.1f),
                shape = RoundedCornerShape(12.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, accentColor.copy(alpha = 0.4f))
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("15", color = accentColor, fontWeight = FontWeight.Bold, fontSize = 24.sp)
                    Text("SEC", color = accentColor, fontSize = 8.sp)
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Table Arena Placeholder
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp)
                .background(Color(0xFF09101D), RoundedCornerShape(16.dp)),
            contentAlignment = Alignment.Center
        ) {
            // Table
            Box(
                modifier = Modifier
                    .size(width = 200.dp, height = 120.dp)
                    .background(Color(0xFF5B3217), RoundedCornerShape(60.dp))
                    .padding(8.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color(0xFF201006), RoundedCornerShape(50.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("CURRENT WORD", color = Color(0xFF8A6D53), fontSize = 8.sp, fontWeight = FontWeight.Bold)
                        Text(
                            matchState.typingText.ifEmpty { matchState.currentLetter ?: "..." },
                            color = Color(0xFFFFF2D8),
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
            
            // Players would be positioned here
        }

        Spacer(modifier = Modifier.weight(1f))

        // Input Area
        if (isMyTurn) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Surface(
                    modifier = Modifier.weight(1f),
                    color = Color(0xFF0D1728),
                    shape = RoundedCornerShape(14.dp),
                    border = androidx.compose.foundation.BorderStroke(1.5.dp, accentColor.copy(alpha = 0.5f))
                ) {
                    BasicTextField(
                        value = inputText,
                        onValueChange = { inputText = it },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        textStyle = TextStyle(color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.SemiBold),
                        cursorBrush = SolidColor(accentColor),
                        singleLine = true
                    )
                }
                
                IconButton(
                    onClick = { 
                        onSendMessage(inputText)
                        inputText = ""
                    },
                    modifier = Modifier
                        .size(50.dp)
                        .background(accentColor, RoundedCornerShape(14.dp))
                ) {
                    Icon(Icons.Default.Send, contentDescription = null, tint = Color.Black)
                }
            }
        }
    }
}
