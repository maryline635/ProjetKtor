package gaur.himanshu.ktorclient.model

import kotlinx.serialization.Serializable
 // api pour les commentaire
@Serializable
data class Comment(
    val body: String,
    val email: String,
    val id: Int,
    val name: String,
    val postId: Int
)