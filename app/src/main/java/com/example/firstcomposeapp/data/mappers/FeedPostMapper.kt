package com.example.firstcomposeapp.data.mappers

import com.example.firstcomposeapp.data.db.FeedPostEntity
import com.example.firstcomposeapp.data.mappers.DateFormatter.toFormattedDate
import com.example.firstcomposeapp.data.network.model.feedPost.PostListResponse
import com.example.firstcomposeapp.data.network.model.feedPost.PostViewDto
import com.example.firstcomposeapp.domain.entities.FeedPost
import com.example.firstcomposeapp.domain.entities.StatisticItem
import com.example.firstcomposeapp.domain.entities.StatisticType
import javax.inject.Inject

class FeedPostMapper @Inject constructor() {
    fun mapDtoToEntityModel(postViewDto: PostViewDto): FeedPost {
        return FeedPost(
            id = postViewDto.post.id,
            communityName = postViewDto.community.title,
            publicationDate = postViewDto.post.published.toFormattedDate(),
            avatarUrl = postViewDto.community.icon,
            contentText = if (postViewDto.post.body.isNullOrBlank())
                postViewDto.post.name
            else
                postViewDto.post.name,
            contentImageUrl = postViewDto.post.thumbnailUrl,
            statistics = listOf(
                // TODO:
                StatisticItem(StatisticType.VIEWS, 1),
                StatisticItem(StatisticType.COMMENTS, postViewDto.counts.comments),
                StatisticItem(StatisticType.SHARES, 1),
                StatisticItem(StatisticType.LIKES, postViewDto.counts.score),
            ),
            isLiked = false
        )
    }

    fun mapListResponseToListFeedPost(postListResponse: PostListResponse): List<FeedPost> {
        return postListResponse.posts.map {
            mapDtoToEntityModel(it)
        }
    }

    fun mapEntityModelToDbModel(feedPost: FeedPost): FeedPostEntity {
        return FeedPostEntity(
            id = feedPost.id,
            communityName = feedPost.communityName,
            publicationDate = feedPost.publicationDate,
            avatarUrl = feedPost.avatarUrl,
            contentText = feedPost.contentText,
            contentImageUrl = feedPost.contentImageUrl,
            viewsCount = feedPost.statistics.countOf(StatisticType.VIEWS),
            commentsCount = feedPost.statistics.countOf(StatisticType.COMMENTS),
            sharesCount = feedPost.statistics.countOf(StatisticType.SHARES),
            likesCount = feedPost.statistics.countOf(StatisticType.LIKES)
        )
    }

    fun mapDbModelToEntity(feedPostEntity: FeedPostEntity): FeedPost {
        return FeedPost(
            id = feedPostEntity.id,
            communityName = feedPostEntity.communityName,
            publicationDate = feedPostEntity.publicationDate,
            avatarUrl = feedPostEntity.avatarUrl,
            contentText = feedPostEntity.contentText,
            contentImageUrl = feedPostEntity.contentImageUrl,
            statistics = listOf(
                StatisticItem(
                    type = StatisticType.VIEWS,
                    count = feedPostEntity.viewsCount
                ),
                StatisticItem(
                    type = StatisticType.COMMENTS,
                    count = feedPostEntity.commentsCount
                ),
                StatisticItem(
                    type = StatisticType.LIKES,
                    count = feedPostEntity.likesCount
                ),
                StatisticItem(
                    type = StatisticType.SHARES,
                    count = feedPostEntity.sharesCount
                ),
            ),
            isLiked = true
        )
    }

    private fun List<StatisticItem>.countOf(type: StatisticType): Int =
        find { it.type == type }?.count ?: 0
}
