package com.itera.pam.p10.solusi

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p10.GEMINI_API_KEY
import com.itera.pam.p10.GEMINI_BASE_URL
import com.itera.pam.p10.GEMINI_MODEL
import com.itera.pam.p10.AiRepository
import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.call.body
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

@Serializable
private data class GeminiPartSolusi(val text: String)

@Serializable
private data class GeminiContentSolusi(val parts: List<GeminiPartSolusi>)

@Serializable
private data class GeminiRequestSolusi(val contents: List<GeminiContentSolusi>)

@Serializable
private data class GeminiCandidateSolusi(val content: GeminiContentSolusi? = null)

@Serializable
private data class GeminiResponseSolusi(val candidates: List<GeminiCandidateSolusi>? = null)

class RealAiRepositorySolusi(
    private val client: HttpClient = HttpClient {
        install(ContentNegotiation) {
            json(Json { ignoreUnknownKeys = true })
        }
    }
) : AiRepository {
    override suspend fun ask(prompt: String): Result<String> {
        if (GEMINI_API_KEY == "YOUR_API_KEY_HERE") {
            return Result.failure(IllegalStateException("Isi GEMINI_API_KEY untuk menggunakan Gemini API."))
        }

        return try {
            val response = client.post("$GEMINI_BASE_URL/$GEMINI_MODEL:generateContent?key=$GEMINI_API_KEY") {
                contentType(ContentType.Application.Json)
                setBody(
                    GeminiRequestSolusi(
                        contents = listOf(
                            GeminiContentSolusi(parts = listOf(GeminiPartSolusi(text = prompt)))
                        )
                    )
                )
            }

            if (!response.status.isSuccess()) {
                return Result.failure(IllegalStateException("Gemini API mengembalikan HTTP ${response.status.value}."))
            }

            val text = response.body<GeminiResponseSolusi>()
                .candidates
                ?.firstOrNull()
                ?.content
                ?.parts
                ?.firstOrNull()
                ?.text
                ?: return Result.failure(IllegalStateException("Tidak ada jawaban dari Gemini (mungkin terkena safety filter)."))

            Result.success(text)
        } catch (cancelled: CancellationException) {
            throw cancelled
        } catch (error: Exception) {
            Result.failure(error)
        }
    }

    fun close() = client.close()
}

@Composable
fun Handson1ScreenSolusi() {
    var input by remember { mutableStateOf("Apa itu Kotlin Multiplatform? Jawab singkat.") }
    var result by remember { mutableStateOf("Belum ada jawaban.") }
    var isLoading by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()
    val repository = remember { RealAiRepositorySolusi() }

    DisposableEffect(repository) {
        onDispose { repository.close() }
    }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Solusi 1: Panggil Gemini API")
        Text("Memerlukan API key yang dikonfigurasi secara lokal; jangan commit key ke Git.")
        OutlinedTextField(
            value = input,
            onValueChange = { input = it },
            label = { Text("Pertanyaan") },
            enabled = !isLoading
        )
        Button(
            onClick = {
                val prompt = input.trim()
                if (prompt.isNotEmpty()) {
                    isLoading = true
                    scope.launch {
                        result = repository.ask(prompt).fold(
                            onSuccess = { it },
                            onFailure = { "Error: ${it.message ?: "Permintaan gagal."}" }
                        )
                        isLoading = false
                    }
                }
            },
            enabled = !isLoading && input.isNotBlank()
        ) {
            Text(if (isLoading) "Meminta jawaban..." else "Tanya Gemini")
        }
        Text(result)
    }
}
