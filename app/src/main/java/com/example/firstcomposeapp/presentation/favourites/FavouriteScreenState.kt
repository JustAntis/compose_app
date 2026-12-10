package com.example.firstcomposeapp.presentation.favourites

import com.example.firstcomposeapp.domain.entities.FeedPost

sealed interface FavouriteScreenState {
    data class Posts(val posts: List<FeedPost>): FavouriteScreenState
    data object Loading: FavouriteScreenState
}