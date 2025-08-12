package com.dcoding.cryptoview.data.remote.dto

import com.dcoding.cryptoview.domain.model.Coin

fun CoinDTO.toCoinDomain() = Coin(
    id = this.id, isActive = this.isActive, name = this.name, rank = this.rank, symbol = this.symbol
)