package com.dcoding.cryptoview.domain.repository

import com.dcoding.cryptoview.domain.model.Coin
import com.dcoding.cryptoview.domain.model.CoinDetail

interface CoinRepository {

    suspend fun getCoins(): List<Coin>

    suspend fun getCoinById(coinId: String): CoinDetail
}