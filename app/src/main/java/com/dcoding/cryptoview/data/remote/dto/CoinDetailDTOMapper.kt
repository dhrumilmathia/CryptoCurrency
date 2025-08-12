package com.dcoding.cryptoview.data.remote.dto

import com.dcoding.cryptoview.domain.model.CoinDetail

fun CoinDetailDTO.toCoinDetailDomain() = CoinDetail(
    name = this.name,
    description = this.description,
    rank = this.rank,
    symbol = this.symbol,
    isActive = this.isActive,
    tags = this.tags.map { CoinDetail.Tag(name = it.name) },
    team = this.team.map { CoinDetail.Team(name = it.name) },
)