package com.zion.core.ui_models

import kotlinx.serialization.Serializable

@Serializable
data class MinutesData(
    val minutesContent: String,
    val dateLogged: String
)
