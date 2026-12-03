package com.itera.pam.p10.solusi

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p10.AiRepository
import com.itera.pam.p10.MockAiRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

data class ChatMessageSolusi(val isUser: Boolean, val text: String)

@Composable
fun Handson3ScreenSolusi() {
    val messages = remember { mutableStateOf(emptyList<ChatMessageSolusi>()) }
    var input by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }
    val repository: AiRepository = remember { MockAiRepository() }
    val scope = rememberCoroutineScope()

    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Solusi 3: AI-Powered Chat")
        LazyColumn(modifier = Modifier.heightIn(max = 360.dp)) {
            items(messages.value) { message ->
                Row(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                    horizontalArrangement = if (message.isUser) Arrangement.End else Arrangement.Start
                ) {
                    Text(
                        text = message.text,
                        modifier = Modifier
                            .background(
                                color = if (message.isUser) MaterialTheme.colorScheme.primaryContainer
                                else MaterialTheme.colorScheme.secondaryContainer,
                                shape = RoundedCornerShape(12.dp)
                            )
                            .padding(12.dp)
                    )
                }
            }
        }
        if (isLoading) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                CircularProgressIndicator()
                Text("AI sedang menyiapkan jawaban...")
            }
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = input,
                onValueChange = { input = it },
                label = { Text("Pesan") },
                modifier = Modifier.weight(1f),
                enabled = !isLoading
            )
            Button(
                onClick = {
                    val prompt = input.trim()
                    if (prompt.isNotEmpty()) {
                        messages.value = messages.value + ChatMessageSolusi(isUser = true, text = prompt)
                        input = ""
                        isLoading = true
                        scope.launch {
                            val reply = try {
                                repository.ask(prompt).getOrElse { "Error: ${it.message ?: "Permintaan gagal."}" }
                            } catch (cancelled: CancellationException) {
                                throw cancelled
                            } catch (error: Exception) {
                                "Error: ${error.message ?: "Permintaan gagal."}"
                            } finally {
                                isLoading = false
                            }
                            messages.value = messages.value + ChatMessageSolusi(isUser = false, text = reply)
                        }
                    }
                },
                enabled = input.isNotBlank() && !isLoading
            ) {
                Text("Kirim")
            }
        }
    }
}
