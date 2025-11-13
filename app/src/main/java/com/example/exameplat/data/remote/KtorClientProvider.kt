// app/src/main/java/com/example/exameplat/data/remote/KtorClientProvider.kt
package com.example.exameplat.data.remote

import io.ktor.client.HttpClient
import io.ktor.client.engine.android.Android
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.request.header
import io.ktor.http.HttpHeaders
import io.ktor.http.URLProtocol
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

object KtorClientProvider {

    private const val API_KEY =
        "6f8c2f757cc81e9950a05aeed8292abff853114ebc731977f3f5a580b1e9371a" // la de Canvas

    val client: HttpClient by lazy {
        HttpClient(Android) {
            install(ContentNegotiation) {
                json(
                    Json {
                        ignoreUnknownKeys = true
                        prettyPrint = false
                    }
                )
            }

            install(Logging) {
                level = LogLevel.BODY
            }

            // ⚠️ AQUÍ solo se pone protocolo + host
            defaultRequest {
                url {
                    protocol = URLProtocol.HTTPS
                    host = "rest.coincap.io"    // ✅ solo el dominio
                }
                header(HttpHeaders.Authorization, "Bearer $API_KEY")
            }
        }
    }
}
