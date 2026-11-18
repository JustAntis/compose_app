package com.example.firstcomposeapp.navigation

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.firstcomposeapp.navigation.routes.Favourite
import com.example.firstcomposeapp.navigation.routes.HomeGraph
import com.example.firstcomposeapp.navigation.routes.Profile

@RequiresApi(Build.VERSION_CODES.TIRAMISU)
@Composable
fun AppNavGraph(
    navHostController: NavHostController,
    newsFeedScreenContent: @Composable () -> Unit,
    favouriteScreenContent: @Composable () -> Unit,
    profileScreenContent: @Composable () -> Unit,
    commentsScreenContent: @Composable (Int) -> Unit,
){
    NavHost(
        navController = navHostController,
        startDestination = HomeGraph,
    ) {
        homeScreenNavGraph(newsFeedScreenContent, commentsScreenContent)
        composable<Favourite>{
            favouriteScreenContent()
        }
        composable<Profile>{
            profileScreenContent()
        }
    }
}