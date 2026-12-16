package com.example.firstcomposeapp.presentation.news

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.firstcomposeapp.domain.entities.FeedPost
import com.example.firstcomposeapp.domain.entities.StatisticItem
import com.example.firstcomposeapp.domain.entities.StatisticType
import com.example.firstcomposeapp.domain.usecases.ChangeFavouriteStatusUseCase
import com.example.firstcomposeapp.domain.usecases.GetFeedPostsUseCase
import com.example.firstcomposeapp.domain.usecases.LoadFeedPostsUseCase
import com.example.firstcomposeapp.domain.usecases.RemovePostUseCase
import dagger.hilt.android.lifecycle.HiltViewModel

import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.coroutines.cancellation.CancellationException

@HiltViewModel
class NewsFeedViewModel @Inject constructor(
    private val getFeedPostsUseCase: GetFeedPostsUseCase,
    private val loadFeedPostsUseCase: LoadFeedPostsUseCase,
    private val changeFavouriteStatusUseCase: ChangeFavouriteStatusUseCase,
    private val removePostUseCase: RemovePostUseCase
) : ViewModel() {

    private val feedPosts = getFeedPostsUseCase.invoke()
    private val _eventErrorChannel = Channel<String>(Channel.BUFFERED)
    val eventErrorChannel = _eventErrorChannel.receiveAsFlow()
    private val errorMessageState = MutableStateFlow<String?>(null)
    private val isLoadingNext = MutableStateFlow(false)

    init {
        loadNextData()
    }
    val screenState = combine(feedPosts, errorMessageState, isLoadingNext){
        posts, error, loading ->
        when{
            posts.isNotEmpty() -> NewsFeedScreenState.Posts(posts, loading)
            error == null && loading -> NewsFeedScreenState.Loading
            error != null && !loading -> NewsFeedScreenState.Error(error)
            else -> NewsFeedScreenState.Posts(emptyList())
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), NewsFeedScreenState.Loading)


    fun loadNextData() {
        if (isLoadingNext.value) return
        isLoadingNext.value = true
        errorMessageState.value = null
        viewModelScope.launch {
            try {
                runCatching {
                    loadFeedPostsUseCase.invoke()
                }.onFailure {
                    if (it is CancellationException) throw it
                    val errorMessage = it.message ?: "Something Went Wrong"
                    val currentState = screenState.value
                    if (currentState is NewsFeedScreenState.Posts && currentState.posts.isNotEmpty()){
                        _eventErrorChannel.send(errorMessage)
                    } else{
                        errorMessageState.value = errorMessage
                    }
                }
            }finally {
                isLoadingNext.value = false
            }
        }
    }


    fun onClickStatistic(item: StatisticItem, feedPost: FeedPost) {
        when (item.type) {
            StatisticType.VIEWS -> {}
            StatisticType.COMMENTS -> {}
            StatisticType.SHARES -> {}
            StatisticType.LIKES -> {
                viewModelScope.launch {
                    changeFavouriteStatusUseCase(feedPost)
                }
            }
        }
    }

    fun delete(feedPostId: Int) {
        removePostUseCase.invoke(feedPostId)
    }

}