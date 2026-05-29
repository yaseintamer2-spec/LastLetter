package com.example.myapplication.model

import kotlinx.serialization.Serializable

@Serializable
data class Player(
    val userId: String,
    val username: String,
    val avatarId: String,
    val rp: Int = 0,
    val hearts: Int = 3,
    val wordsPlayed: Int = 0,
    val eliminated: Boolean = false
)

@Serializable
data class MatchState(
    val id: String,
    val mode: String, // duos, trios, squads
    val ranked: Boolean,
    val status: String, // waiting, in_progress, finished
    val currentPlayerIndex: Int = 0,
    val currentLetter: String? = null,
    val typingText: String = "",
    val turnDeadlineAt: String? = null,
    val players: List<Player> = emptyList()
)

@Serializable
data class Profile(
    val id: String,
    val username: String,
    val avatarId: String,
    val coins: Int = 0,
    val rp: Int = 0,
    val wins: Int = 0,
    val totalGames: Int = 0,
    val placementsPlayed: Int = 0,
    val uniqueCode: String
)
