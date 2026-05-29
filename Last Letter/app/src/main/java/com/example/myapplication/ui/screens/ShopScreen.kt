package com.example.myapplication.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Block
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShopScreen(onBack: () -> Unit, onPurchase: (String) -> Unit) {
    val backgroundColor = Color(0xFF080C18)
    val accentColor = Color(0xFF00D4FF)
    val cardColor = Color(0xFF0D1728)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Shop", color = Color.White, fontWeight = FontWeight.Bold) },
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
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Remove Ads Section
            Surface(
                onClick = { onPurchase("remove_ads") },
                color = accentColor.copy(alpha = 0.1f),
                shape = RoundedCornerShape(20.dp),
                border = androidx.compose.foundation.BorderStroke(2.dp, accentColor)
            ) {
                Row(
                    modifier = Modifier.padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.Block, contentDescription = null, tint = accentColor, modifier = Modifier.size(32.dp))
                    Spacer(modifier = Modifier.width(16.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text("REMOVE ALL ADS", color = Color.White, fontWeight = FontWeight.ExtraBold, fontSize = 18.sp)
                        Text("Play without interruptions forever.", color = Color.Gray, fontSize = 12.sp)
                    }
                    Text("$4.99", color = accentColor, fontWeight = FontWeight.Bold)
                }
            }

            Text("COIN PACKAGES", color = Color.Gray, fontSize = 12.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)

            // Coin Packages
            CoinPackageItem("Starter Pack", "500 Coins", "$0.99", Icons.Default.Star, onPurchase)
            CoinPackageItem("Pro Bundle", "2,500 Coins", "$3.99", Icons.Default.Star, onPurchase)
            CoinPackageItem("Elite Stash", "10,000 Coins", "$9.99", Icons.Default.Star, onPurchase)
            CoinPackageItem("Whale Vault", "50,000 Coins", "$39.99", Icons.Default.Star, onPurchase)
        }
    }
}

@Composable
fun CoinPackageItem(name: String, amount: String, price: String, icon: ImageVector, onPurchase: (String) -> Unit) {
    Surface(
        onClick = { onPurchase(name) },
        color = Color(0xFF0D1728),
        shape = RoundedCornerShape(16.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF1A2540))
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(modifier = Modifier.size(44.dp).background(Color(0xFFFFD86B).copy(alpha = 0.1f), RoundedCornerShape(12.dp)), contentAlignment = Alignment.Center) {
                Text("🪙", fontSize = 20.sp)
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(name, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Text(amount, color = Color(0xFFFFD86B), fontWeight = FontWeight.Medium, fontSize = 13.sp)
            }
            Text(price, color = Color.White, fontWeight = FontWeight.Bold)
        }
    }
}
