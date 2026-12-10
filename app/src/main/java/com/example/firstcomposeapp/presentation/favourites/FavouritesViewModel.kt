package com.example.firstcomposeapp.presentation.favourites

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.firstcomposeapp.domain.entities.FeedPost
import com.example.firstcomposeapp.domain.usecases.ChangeFavouriteStatusUseCase
import com.example.firstcomposeapp.domain.usecases.GetFavouritePostsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FavouritesViewModel @Inject constructor(
    private val getFavouritePostsUseCase: GetFavouritePostsUseCase,
    private val changeFavouriteStatusUseCase: ChangeFavouriteStatusUseCase
) : ViewModel() {
    val favouritesPosts: StateFlow<FavouriteScreenState> = getFavouritePostsUseCase.invoke()
        .map {
            FavouriteScreenState.Posts(it)
        }
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            FavouriteScreenState.Loading
        )
    fun changeLikedStatus(post: FeedPost){
        viewModelScope.launch {
            changeFavouriteStatusUseCase.invoke(post)
        }
    }
}