package com.rzhurid.navigation.params

import kotlinx.serialization.Serializable

@Serializable
data class User(
    val useName: String,
    val userInfo: String,
    val imgUrl: String
)
