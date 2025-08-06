package com.dcoding.cryptoview.presentation.coin_detail

import com.dcoding.cryptoview.domain.model.CoinDetail

data class CoinDetailState(
    val isLoading: Boolean = false,
    val coin: CoinDetail? = null,
    val error: String = ""
)
