package com.example.firstcomposeapp.navigation

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import androidx.navigation.toRoute
import com.example.firstcomposeapp.navigation.routes.Comments
import com.example.firstcomposeapp.navigation.routes.Home
import com.example.firstcomposeapp.navigation.routes.HomeGraph


@RequiresApi(Build.VERSION_CODES.TIRAMISU)
fun NavGraphBuilder.homeScreenNavGraph(
    newsFeedScreenContent: @Composable () -> Unit,
    commentsScreenContent: @Composable (Int) -> Unit,
    ) {
    navigation<HomeGraph>(
        startDestination = Home,
    ) {
        composable<Home> {
            newsFeedScreenContent()
        }
        composable<Comments>{
            val args = it.toRoute<Comments>()
            commentsScreenContent(args.id)
        }
    }
}