package com.example.firstcomposeapp.navigation.routes

import kotlinx.serialization.Serializable

@Serializable
object HomeGraph

@Serializable
object Home

@Serializable
data class Comments(val id: Int)

@Serializable
object Profile

@Serializable
object Favourite