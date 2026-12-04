package com.itera.pam.p6.solusi

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

@kotlinx.serialization.Serializable
data class RepositoryUserSolusi(val id: Int, val name: String, val email: String)

class UserRepositorySolusi {
    private val client = HttpClient {
        install(ContentNegotiation) {
            json(kotlinx.serialization.json.Json { ignoreUnknownKeys = true })
        }
    }

    suspend fun getUsers(): List<RepositoryUserSolusi> =
        client.get("https://jsonplaceholder.typicode.com/users").body()
}

sealed interface UserUiStateSolusi {
    data object Loading : UserUiStateSolusi
    data class Success(val users: List<RepositoryUserSolusi>) : UserUiStateSolusi
    data class Error(val pesanUntuk: String) : UserUiStateSolusi
}

class UserListStateHolderSolusi(
    private val repository: UserRepositorySolusi = UserRepositorySolusi()
) {
    private val _state = MutableStateFlow<UserUiStateSolusi>(UserUiStateSolusi.Loading)
    val state: StateFlow<UserUiStateSolusi> = _state.asStateFlow()

    suspend fun load() {
        _state.value = UserUiStateSolusi.Loading
        try {
            _state.value = UserUiStateSolusi.Success(repository.getUsers())
        } catch (error: CancellationException) {
            throw error
        } catch (error: Exception) {
            _state.value = UserUiStateSolusi.Error(error.message ?: "Terjadi kesalahan")
        }
    }
}

@Composable
fun Handson2ScreenSolusi() {
    val holder = remember { UserListStateHolderSolusi() }
    val state by holder.state.collectAsState()

    LaunchedEffect(holder) { holder.load() }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Solusi 2: Repository Pattern & Loading State")
        when (val current = state) {
            UserUiStateSolusi.Loading -> Text("Memuat user...")
            is UserUiStateSolusi.Success -> Text("Berhasil memuat ${current.users.size} user")
            is UserUiStateSolusi.Error -> Text("Gagal: ${current.pesanUntuk}")
        }
    }
}
