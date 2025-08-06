package com.dcoding.cryptoview.data.repostiory

import com.dcoding.cryptoview.domain.model.Coin
import com.dcoding.cryptoview.domain.model.CoinDetail
import com.dcoding.cryptoview.data.remote.CoinPaprikaApi
import com.dcoding.cryptoview.domain.repository.CoinRepository
import javax.inject.Inject

class CoinRepositoryImpl @Inject constructor(
    private val api: CoinPaprikaApi
) : CoinRepository {
    override suspend fun getCoins(): List<Coin> {
        return api.getCoins()
    }

    override suspend fun getCoinById(coinId: String): CoinDetail {
        return api.getCoinById(coinId)
    }
}
