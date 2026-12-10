package com.example.data

import androidx.annotation.Keep
import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.IgnoreExtraProperties
import com.google.firebase.firestore.ServerTimestamp
import java.util.concurrent.TimeUnit

sealed interface UiState<out T> {
    data object Loading : UiState<Nothing>
    data class Success<T>(val data: T) : UiState<T>
    data class Error(val message: String) : UiState<Nothing>
}

enum class MediaType {
    PHOTO,
    VIDEO;

    companion object {
        fun fromRaw(raw: String?): MediaType =
            entries.firstOrNull { it.name.equals(raw, ignoreCase = true) } ?: PHOTO
    }
}

enum class NotificationType {
    LIKE,
    COMMENT,
    FOLLOW,
    MESSAGE;

    companion object {
        fun fromRaw(raw: String?): NotificationType =
            entries.firstOrNull { it.name.equals(raw, ignoreCase = true) } ?: LIKE
    }
}

@Keep
@IgnoreExtraProperties
data class UserProfile(
    @DocumentId val id: String = "",
    val uid: String = "",
    val username: String = "",
    val usernameLower: String = "",
    val displayName: String = "",
    val displayNameLower: String = "",
    val bio: String = "",
    val avatarData: String = "",
    val followersCount: Long = 0L,
    val followingCount: Long = 0L,
    val postsCount: Long = 0L,
    val publicProfile: Boolean = true,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class Post(
    @DocumentId val id: String = "",
    val authorId: String = "",
    val authorName: String = "",
    val authorUsername: String = "",
    val authorAvatarData: String = "",
    val mediaType: String = MediaType.PHOTO.name,
    val imageData: String = "",
    val videoUrl: String = "",
    val caption: String = "",
    val visibility: String = "PUBLIC",
    val likesCount: Long = 0L,
    val commentsCount: Long = 0L,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
) {
    fun resolvedMediaType(): MediaType = MediaType.fromRaw(mediaType)
}

@Keep
@IgnoreExtraProperties
data class PostLike(
    @DocumentId val id: String = "",
    val postId: String = "",
    val userId: String = "",
    @ServerTimestamp val createdAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class PostComment(
    @DocumentId val id: String = "",
    val postId: String = "",
    val authorId: String = "",
    val authorName: String = "",
    val authorUsername: String = "",
    val authorAvatarData: String = "",
    val text: String = "",
    @ServerTimestamp val createdAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class Story(
    @DocumentId val id: String = "",
    val authorId: String = "",
    val authorName: String = "",
    val authorUsername: String = "",
    val authorAvatarData: String = "",
    val mediaType: String = MediaType.PHOTO.name,
    val imageData: String = "",
    val videoUrl: String = "",
    val caption: String = "",
    val visibility: String = "PUBLIC",
    val viewerIds: List<String> = emptyList(),
    @ServerTimestamp val createdAt: Timestamp? = null
) {
    fun resolvedMediaType(): MediaType = MediaType.fromRaw(mediaType)

    fun isActiveWithin24Hours(nowMillis: Long = System.currentTimeMillis()): Boolean {
        val createdMillis = createdAt?.toDate()?.time ?: return true
        return (nowMillis - createdMillis) <= TimeUnit.HOURS.toMillis(24)
    }
}

@Keep
@IgnoreExtraProperties
data class Follow(
    @DocumentId val id: String = "",
    val followerId: String = "",
    val targetId: String = "",
    @ServerTimestamp val createdAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class ChatRoom(
    @DocumentId val id: String = "",
    val participantUids: List<String> = emptyList(),
    val participantNames: Map<String, String> = emptyMap(),
    val participantHandles: Map<String, String> = emptyMap(),
    val lastMessage: String = "",
    val lastSenderId: String = "",
    val unreadRecipientId: String = "",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
) {
    fun partnerUid(myUid: String): String =
        participantUids.firstOrNull { it != myUid } ?: myUid

    fun partnerName(myUid: String): String =
        participantNames[partnerUid(myUid)]?.ifBlank { "SM Smart User" } ?: "SM Smart User"

    fun partnerHandle(myUid: String): String =
        participantHandles[partnerUid(myUid)] ?: ""
}

@Keep
@IgnoreExtraProperties
data class ChatMessage(
    @DocumentId val id: String = "",
    val chatId: String = "",
    val senderId: String = "",
    val participantUids: List<String> = emptyList(),
    val text: String = "",
    val imageData: String = "",
    @ServerTimestamp val createdAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class NotificationItem(
    @DocumentId val id: String = "",
    val recipientId: String = "",
    val actorId: String = "",
    val actorName: String = "",
    val actorUsername: String = "",
    val actorAvatarData: String = "",
    val type: String = NotificationType.LIKE.name,
    val targetId: String = "",
    val previewText: String = "",
    val unread: Boolean = true,
    @ServerTimestamp val createdAt: Timestamp? = null
) {
    fun resolvedType(): NotificationType = NotificationType.fromRaw(type)
}

fun formatRelativeTime(timestamp: Timestamp?): String {
    val timeMillis = timestamp?.toDate()?.time ?: return "Just now"
    val diffMillis = (System.currentTimeMillis() - timeMillis).coerceAtLeast(0L)
    val seconds = diffMillis / 1000L
    return when {
        seconds < 60 -> "Just now"
        seconds < 3600 -> "${seconds / 60}m"
        seconds < 86400 -> "${seconds / 3600}h"
        seconds < 604800 -> "${seconds / 86400}d"
        else -> "${seconds / 604800}w"
    }
}

fun buildChatId(uidA: String, uidB: String): String {
    return if (uidA <= uidB) "${uidA}_${uidB}" else "${uidB}_${uidA}"
}