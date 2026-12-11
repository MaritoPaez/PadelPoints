package com.example.padelpoints.presentation.network

import org.json.JSONObject

data class SyncedPadelState(
    val servingTeam: Int?,
    val team1Points: Int,
    val team2Points: Int,
    val team1Games: Int,
    val team2Games: Int,
    val maxGames: Int,
    val useTiebreak: Boolean,
    val isGoldPoint: Boolean,
    val isTiebreak: Boolean,
    val winnerTeam: Int?
) {
    fun toJson(): String {
        val json = JSONObject()
        json.put("servingTeam", servingTeam ?: -1)
        json.put("team1Points", team1Points)
        json.put("team2Points", team2Points)
        json.put("team1Games", team1Games)
        json.put("team2Games", team2Games)
        json.put("maxGames", maxGames)
        json.put("useTiebreak", useTiebreak)
        json.put("isGoldPoint", isGoldPoint)
        json.put("isTiebreak", isTiebreak)
        json.put("winnerTeam", winnerTeam ?: -1)
        return json.toString()
    }
}
