package com.zion.core.ui_models

import kotlinx.serialization.Serializable

@Serializable
data class ContributionData(
    val name: String,
    val contributionAmt: Int
)
