package com.dcoding.cryptoview.presentation.coin_list

import com.dcoding.cryptoview.domain.model.Coin

data class CoinListState(
    val isLoading: Boolean = false,
    val coins: List<Coin> = emptyList(),
    val error: String = ""
)
