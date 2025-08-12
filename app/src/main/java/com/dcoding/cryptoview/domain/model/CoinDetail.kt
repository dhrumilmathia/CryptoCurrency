package com.dcoding.cryptoview.domain.model


data class CoinDetail(
    val name: String = "",
    val description: String = "",
    val rank: Int = 0,
    val symbol: String = "",
    val isActive: Boolean = false,
    val tags: List<Tag> = emptyList(),
    val team: List<Team> = emptyList()
) {
    data class Tag(
        val name: String = ""
    )
    data class Team(
        val name: String = "",
        val position: String = ""
    )
}