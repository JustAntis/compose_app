package com.example.firstcomposeapp.presentation.favourites

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.firstcomposeapp.presentation.news.NewsCard

@Composable
fun FavouritesScreen(
    viewModel: FavouritesViewModel = hiltViewModel<FavouritesViewModel>()
){
    val state = viewModel.favouritesPosts.collectAsStateWithLifecycle()

    when(val currentState = state.value){
        FavouriteScreenState.Loading -> {
            Box(
                modifier = Modifier
                    .fillMaxSize(),
                contentAlignment = Alignment.Center
            ){
                CircularProgressIndicator()
            }
        }
        is FavouriteScreenState.Posts -> {
            if(currentState.posts.isEmpty()){
                Box(
                    modifier = Modifier
                        .fillMaxSize(),
                    contentAlignment = Alignment.Center
                ){
                    Text("No liked posts yet.", color = Color.Gray)
                }
            }else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    items(items = currentState.posts, key = { it.id }) { feedPost ->
                        NewsCard(
                            feedPost = feedPost,
                            onLikeClickListener = { viewModel.changeLikedStatus(feedPost) },
                            onShareClickListener = { },
                            onCommentClickListener = { },
                            onViewsClickListener = { }
                        )
                    }
                }
            }
        }
    }
}