package com.itera.pam.p6.solusi

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import kotlinx.coroutines.CancellationException

@Serializable
private data class RemoteUserSolusi(val id: Int, val name: String, val email: String)

private val userClientSolusi = HttpClient {
    install(ContentNegotiation) {
        json(Json { ignoreUnknownKeys = true })
    }
}

private suspend fun fetchUsersSolusi(): List<RemoteUserSolusi> =
    userClientSolusi.get("https://jsonplaceholder.typicode.com/users").body()

@Composable
fun Handson1ScreenSolusi() {
    var result by remember { mutableStateOf("Memuat data...") }
    var loading by remember { mutableStateOf(true) }
    var reloadToken by remember { mutableIntStateOf(0) }

    LaunchedEffect(reloadToken) {
        loading = true
        try {
            val users = fetchUsersSolusi()
            result = "Berhasil mengambil ${users.size} user dari API."
        } catch (error: CancellationException) {
            throw error
        } catch (error: Exception) {
            result = "Gagal mengambil data: ${error.message ?: "Kesalahan tidak diketahui"}"
        } finally {
            loading = false
        }
    }

    Column(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
        Text("Solusi 1: Ktor Client Dasar & GET Request")
        Text(result)
        if (!loading) {
            Button(onClick = { reloadToken++ }) {
                Text("Muat Ulang")
            }
        }
    }
}
