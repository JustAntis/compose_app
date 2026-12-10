package com.example.firstcomposeapp.domain.usecases

import com.example.firstcomposeapp.domain.entities.FeedPost
import com.example.firstcomposeapp.domain.repositories.LemmyRepository
import javax.inject.Inject

class ChangeFavouriteStatusUseCase @Inject constructor(
    private val repository: LemmyRepository,
) {
    suspend operator fun invoke(post: FeedPost) =
        if (post.isLiked)
            repository.deleteFromFavouritePost(post.id)
        else
            repository.addToFavouritePost(post)
}