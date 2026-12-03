package com.itera.pam.p10.solusi

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p10.MockAiRepository
import kotlinx.coroutines.launch

private const val SYSTEM_INSTRUCTION =
    "Kamu adalah asisten yang menjawab singkat, maksimal 2 kalimat, dalam Bahasa Indonesia."

fun buildPromptSolusi(userInput: String): String = "$SYSTEM_INSTRUCTION\n\n${userInput.trim()}"

@Composable
fun Handson2ScreenSolusi() {
    var input by remember { mutableStateOf("Apa itu Kotlin Multiplatform?") }
    var promptPreview by remember { mutableStateOf("") }
    var answer by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()
    val repository = remember { MockAiRepository() }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Solusi 2: Prompt Engineering")
        OutlinedTextField(value = input, onValueChange = { input = it }, label = { Text("Pertanyaan") })
        Button(
            onClick = {
                promptPreview = buildPromptSolusi(input)
                isLoading = true
                scope.launch {
                    answer = repository.ask(promptPreview).fold(
                        onSuccess = { it },
                        onFailure = { "Error: ${it.message ?: "Permintaan gagal."}" }
                    )
                    isLoading = false
                }
            },
            enabled = input.isNotBlank() && !isLoading
        ) {
            Text(if (isLoading) "Menunggu jawaban..." else "Kirim dengan instruksi sistem")
        }
        Text("Prompt yang dikirim:")
        Text(promptPreview.ifBlank { "(belum dikirim)" })
        Text("Jawaban AI (mock):")
        Text(answer.ifBlank { "(belum ada jawaban)" })
    }
}
