package com.dcoding.cryptoview.data.remote.dto

import com.dcoding.cryptoview.domain.model.CoinDetail

fun CoinDetailDTO.toCoinDetailDomain() = CoinDetail(
    name = "", description = "", rank = "", symbol = "", isActive = false, tags = emptyList(), team = emptyList()
)