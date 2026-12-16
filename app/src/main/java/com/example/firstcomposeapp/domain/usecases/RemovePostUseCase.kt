package com.example.firstcomposeapp.domain.usecases

import com.example.firstcomposeapp.domain.repositories.LemmyRepository
import javax.inject.Inject

class RemovePostUseCase @Inject constructor(
    private val repository: LemmyRepository
) {
    operator fun invoke(postId: Int) = repository.removePost(postId)
}