package com.dcoding.cryptoview.domain.use_case.get_coins

import com.dcoding.cryptoview.common.Resource
import com.dcoding.cryptoview.domain.model.Coin
import com.dcoding.cryptoview.domain.repository.CoinRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class GetCoinsUseCase @Inject constructor(
    private val repository: CoinRepository
) {
    operator fun invoke(): Flow<Resource<List<Coin>>> = flow {
        emit(Resource.Loading())
        emit(repository.getCoins())
    }
}