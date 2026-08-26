package gaur.himanshu.ktorclient.client

import gaur.himanshu.ktorclient.model.Comment
import gaur.himanshu.ktorclient.model.Post
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.DefaultRequest
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.ANDROID
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.request.delete
import io.ktor.client.request.get
import io.ktor.client.request.headers
import io.ktor.client.request.parameter
import io.ktor.client.request.patch
import io.ktor.client.request.post
import io.ktor.client.request.put
import io.ktor.client.request.setBody
import io.ktor.client.statement.HttpResponse
import io.ktor.http.ContentType
import io.ktor.http.HttpHeaders
import io.ktor.http.URLProtocol
import io.ktor.http.contentType
import io.ktor.http.path
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

class KtorClient {

    // https://jsonplaceholder.typicode.com/posts
    companion object {
        fun getClient(): HttpClient = HttpClient {
            install(ContentNegotiation) { //negotiation de contenue avec le serveur grace a json
                json(json = Json {
                    ignoreUnknownKeys = true
                })
            }

            //installer les delai d'attente http
            install(HttpTimeout) {
                socketTimeoutMillis = 3000
                requestTimeoutMillis = 3000
                connectTimeoutMillis = 3000
            }

            //installation des requetes par defaut
            install(DefaultRequest) {
                url {
                    host = "jsonplaceholder.typicode.com"
                    protocol = URLProtocol.HTTPS

                    //en tete
                    headers {
                        append(HttpHeaders.Authorization, "faklfjalkfjlasjfalksf")
                    }
                }
            }

            //installer l'outil de connexion qui sert a enregistrer tout ce qui sert a la communication reseau
            install(Logging) {
                logger = Logger.ANDROID
                level = LogLevel.ALL
            }

        }
    }

    //liste de requetes post et utiliser get client pour obtenir votre client http
    suspend fun getPosts(): List<Post> {
        return getClient().get("/posts")
            .body<List<Post>>()
    }

    // requete pour publier le message
    suspend fun postPost(post: Post): Post {
        return getClient().post {
            url {
                path("/posts")
            }
            contentType(ContentType.Application.Json)
            setBody(post)
        }.body<Post>()
    }

    // lorsque l'on veut mettre a jour un seul champs dans le corp de la requete
    suspend fun patch(map: Map<String, String>, id: Int): Post {
        return getClient().patch {
            url {
                path("/posts/${id}")
                //type de contenue de l'application
                contentType(ContentType.Application.Json)
                setBody(map)
            }
        }.body<Post>()
    }

    suspend fun put(post: Post, id: Int): Post {
        return getClient().put {
            url {
                path("/posts/${id}")
                contentType(ContentType.Application.Json)
                setBody(post)
            }
        }.body<Post>()
    }

    suspend fun delete(id: Int): HttpResponse {
        return getClient().delete {
            url {
                path("/posts/${id}")
            }
        }
    }

    // https://jsonplaceholder.typicode.com/comments?postId=1

    //fonction de recuperation de commentaire
    suspend fun getComments(id: Int): List<Comment> {
        return getClient().get {
            url {
                path("/comments")
                parameter("postId", id)
            }
        }.body<List<Comment>>()
    }

}