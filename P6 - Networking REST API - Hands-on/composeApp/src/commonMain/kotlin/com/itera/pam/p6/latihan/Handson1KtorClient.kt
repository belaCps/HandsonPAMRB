package com.itera.pam.p6.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.serialization.kotlinx.json.json
import kotlin.coroutines.cancellation.CancellationException
import kotlinx.coroutines.launch
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

// Hands-on 1: Ktor Client Dasar & GET Request
// Endpoint: https://jsonplaceholder.typicode.com/users

private const val USERS_URL = "https://jsonplaceholder.typicode.com/users"

@Serializable
data class RemoteUser(
    val id: Int,
    val name: String,
    val email: String
)

// Satu HttpClient dipakai ulang oleh seluruh aplikasi.
val client: HttpClient = HttpClient {
    install(ContentNegotiation) {
        // Server mengirim field lain (username, address, dst.) yang tidak dipakai.
        json(Json { ignoreUnknownKeys = true })
    }
    install(HttpTimeout) {
        requestTimeoutMillis = 10_000
    }
    // Status selain 2xx dilempar sebagai exception.
    expectSuccess = true
}

suspend fun fetchUsers(): List<RemoteUser> =
    client.get(USERS_URL).body()

@Composable
fun Handson1Screen() {
    val scope = rememberCoroutineScope()
    var users by remember { mutableStateOf(emptyList<RemoteUser>()) }
    var info by remember { mutableStateOf("Tekan tombol untuk mengambil data.") }
    var sibuk by remember { mutableStateOf(false) }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Hands-on 1: Ktor Client Dasar & GET Request")
        Button(
            enabled = !sibuk,
            onClick = {
                scope.launch {
                    sibuk = true
                    users = emptyList()
                    info = "Mengambil data..."
                    try {
                        users = fetchUsers()
                        info = "Berhasil: ${users.size} user"
                    } catch (e: CancellationException) {
                        throw e
                    } catch (e: Exception) {
                        info = pesanUntuk(e)
                    } finally {
                        sibuk = false
                    }
                }
            }
        ) { Text("Ambil data") }
        Text(info)
        LazyColumn {
            items(users, key = { it.id }) { user ->
                Text("${user.id}. ${user.name} (${user.email})")
            }
        }
    }
}
