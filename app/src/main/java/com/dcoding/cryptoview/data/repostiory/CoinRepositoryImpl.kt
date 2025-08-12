package com.dcoding.cryptoview.data.repostiory

import com.dcoding.cryptoview.common.Resource
import com.dcoding.cryptoview.domain.model.Coin
import com.dcoding.cryptoview.domain.model.CoinDetail
import com.dcoding.cryptoview.data.remote.CoinPaprikaApi
import com.dcoding.cryptoview.data.remote.dto.toCoinDetailDomain
import com.dcoding.cryptoview.data.remote.dto.toCoinDomain
import com.dcoding.cryptoview.domain.repository.CoinRepository
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

class CoinRepositoryImpl @Inject constructor(
    private val api: CoinPaprikaApi
) : CoinRepository {
    override suspend fun getCoins(): Resource<List<Coin>> {
        return try {
            val dtoList = api.getCoins()
            Resource.Success(dtoList.map { it.toCoinDomain() })
        } catch (e: HttpException) {
            Resource.Error(e.localizedMessage ?: "An unexpected error occurred")
        } catch (e: IOException) {
            Resource.Error(e.localizedMessage ?: "Couldn't reach server. Check your internet connection")
        }
    }

    override suspend fun getCoinById(coinId: String): Resource<CoinDetail> {
        return try {
            val dtoCoinDetail = api.getCoinById(coinId)
            Resource.Success(dtoCoinDetail.toCoinDetailDomain())
        } catch (e: HttpException) {
            Resource.Error(e.localizedMessage ?: "An unexpected error occurred")
        } catch (e: IOException) {
            Resource.Error(e.localizedMessage ?: "Couldn't reach server. Check your internet connection")
        }
    }
}
