package gaur.himanshu.ktorclient.model

import kotlinx.serialization.Serializable

//api pour les requetes post
@Serializable
data class Post(
    val body: String,
    val id: Int,
    val title: String,
    val userId: Int
)