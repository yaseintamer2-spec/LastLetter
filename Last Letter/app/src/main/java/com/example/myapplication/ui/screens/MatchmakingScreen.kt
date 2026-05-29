package com.example.myapplication.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MatchmakingScreen(onBack: () -> Unit, onStartSearch: (String, Boolean) -> Unit) {
    val backgroundColor = Color(0xFF080C18)
    val accentColor = Color(0xFF00D4FF)
    val cardColor = Color(0xFF0D1728)

    var selectedMode by remember { mutableStateOf("squads") }
    var isRanked by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Online Match", color = Color.White, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = null, tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = backgroundColor)
            )
        },
        containerColor = backgroundColor
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Rank Toggle
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(cardColor, RoundedCornerShape(12.dp))
                    .padding(4.dp)
            ) {
                RankToggleButton(
                    label = "Casual",
                    isActive = !isRanked,
                    activeColor = accentColor,
                    modifier = Modifier.weight(1f),
                    onClick = { isRanked = false }
                )
                RankToggleButton(
                    label = "Ranked",
                    isActive = isRanked,
                    activeColor = Color(0xFF86EF3F),
                    modifier = Modifier.weight(1f),
                    onClick = { isRanked = true }
                )
            }

            // Modes
            MatchModeCard("SQUADS", "4 players around one table", Color(0xFFF59E0B), selectedMode == "squads") { selectedMode = "squads" }
            MatchModeCard("TRIOS", "3 players, last one standing", Color(0xFFA855F7), selectedMode == "trios") { selectedMode = "trios" }
            MatchModeCard("DUOS", "1v1 word duel", accentColor, selectedMode == "duos") { selectedMode = "duos" }

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = { onStartSearch(selectedMode, isRanked) },
                colors = ButtonDefaults.buttonColors(containerColor = accentColor),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(28.dp)
            ) {
                Text("Find Match", color = Color.Black, fontWeight = FontWeight.Bold, fontSize = 17.sp)
            }
        }
    }
}

@Composable
fun RankToggleButton(label: String, isActive: Boolean, activeColor: Color, modifier: Modifier, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(
            containerColor = if (isActive) activeColor.copy(alpha = 0.2f) else Color.Transparent
        ),
        shape = RoundedCornerShape(8.dp),
        modifier = modifier
    ) {
        Text(text = label, color = if (isActive) activeColor else Color.Gray, fontSize = 14.sp)
    }
}

@Composable
fun MatchModeCard(label: String, desc: String, accent: Color, isSelected: Boolean, onClick: () -> Unit) {
    Surface(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        color = if (isSelected) accent.copy(alpha = 0.1f) else Color(0xFF0D1728),
        shape = RoundedCornerShape(18.dp),
        border = if (isSelected) androidx.compose.foundation.BorderStroke(2.dp, accent) else null
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(label, color = if (isSelected) accent else Color.White, fontWeight = FontWeight.Bold, fontSize = 17.sp)
            Text(desc, color = Color.Gray, fontSize = 11.sp)
        }
    }
}
