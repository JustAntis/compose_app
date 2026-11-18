package com.example.firstcomposeapp.presentation.main

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.firstcomposeapp.R

sealed class NavigationItem(
    val route: Any,
    val titleResId:Int,
    val icon: ImageVector
) {
    object Home: NavigationItem(
        route = com.example.firstcomposeapp.navigation.routes.HomeGraph,
        titleResId = R.string.home_nav,
        icon = Icons.Outlined.Home
    )
    object Favourite: NavigationItem(
        route = com.example.firstcomposeapp.navigation.routes.Favourite,
        titleResId = R.string.favourite_nav,
        icon = Icons.Outlined.FavoriteBorder
    )
    object Profile: NavigationItem(
        route = com.example.firstcomposeapp.navigation.routes.Profile,
        titleResId = R.string.profile_nav,
        icon = Icons.Outlined.Person
    )
}