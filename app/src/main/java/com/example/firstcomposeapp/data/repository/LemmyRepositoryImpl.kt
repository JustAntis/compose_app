package com.example.firstcomposeapp.data.repository

import com.example.firstcomposeapp.data.db.LemmyDao
import com.example.firstcomposeapp.data.mappers.FeedPostMapper
import com.example.firstcomposeapp.data.mappers.PostCommentMapper
import com.example.firstcomposeapp.data.network.ApiService
import com.example.firstcomposeapp.domain.entities.FeedPost
import com.example.firstcomposeapp.domain.entities.PostComment
import com.example.firstcomposeapp.domain.repositories.LemmyRepository
import jakarta.inject.Inject
import jakarta.inject.Singleton
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update

@Singleton
class LemmyRepositoryImpl @Inject constructor(
    private val apiService: ApiService,
    private val mapperFeedPostMapper: FeedPostMapper,
    private val mapperPostCommentMapper: PostCommentMapper,
    private val dao: LemmyDao
):  LemmyRepository {

    private var nextPage: String? = null
    private val _feedPosts = MutableStateFlow<List<FeedPost>>(emptyList())

    override fun getFeedPosts(): Flow<List<FeedPost>> {
        return combine(_feedPosts, dao.getLikedIds()){ posts, likedIds ->
            val likedSet = likedIds.toSet()
            posts.map {
                it.copy(isLiked = likedSet.contains(it.id))
            }
        }
    }

    override suspend fun loadNextData() {
        val response = apiService.getPosts(pageCursor = nextPage)
        nextPage = response.nextPage
        val listOfFeedPosts = mapperFeedPostMapper.mapListResponseToListFeedPost(response)
        _feedPosts.update {
            it + listOfFeedPosts
        }
    }

    override suspend fun getComments(postId: Int): List<PostComment> {
        val response = apiService.getComments(postId = postId)
        return mapperPostCommentMapper.mapListDtoToEntityList(response)
    }

    override fun getLikedPosts(): Flow<List<FeedPost>> {
        return dao.getLikedPosts().map { list ->
            list.map { feedPostEntity ->
                mapperFeedPostMapper.mapDbModelToEntity(feedPostEntity)
            }
        }
    }

    override suspend fun addToFavouritePost(post: FeedPost) {
       dao.insert(mapperFeedPostMapper.mapEntityModelToDbModel(post))
    }

    override suspend fun deleteFromFavouritePost(postId: Int) {
        dao.deleteById(postId)
    }

    override fun removePost(postId: Int) {
        _feedPosts.update {posts ->
            posts.filter {
                it.id != postId
            }
        }
    }

}