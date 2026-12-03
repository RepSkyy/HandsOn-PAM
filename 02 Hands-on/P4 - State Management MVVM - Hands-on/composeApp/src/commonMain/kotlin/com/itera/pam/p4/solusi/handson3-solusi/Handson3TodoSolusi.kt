package com.itera.pam.p4.solusi

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class TodoSolusi(val id: Int, val text: String, val done: Boolean = false)

data class TodoUiStateSolusi(
    val todos: List<TodoSolusi> = emptyList(),
    val input: String = ""
)

class TodoViewModelSolusi : ViewModel() {
    private val _uiState = MutableStateFlow(TodoUiStateSolusi())
    val uiState: StateFlow<TodoUiStateSolusi> = _uiState.asStateFlow()
    private var nextId = 1

    fun onInputChange(text: String) {
        _uiState.update { it.copy(input = text) }
    }

    fun addTodo() {
        _uiState.update { state ->
            val text = state.input.trim()
            if (text.isBlank()) return@update state
            state.copy(todos = state.todos + TodoSolusi(nextId++, text), input = "")
        }
    }

    fun toggleTodo(id: Int) {
        _uiState.update { state ->
            state.copy(todos = state.todos.map { todo ->
                if (todo.id == id) todo.copy(done = !todo.done) else todo
            })
        }
    }
}

@Composable
fun Handson3ScreenSolusi(viewModel: TodoViewModelSolusi = viewModel { TodoViewModelSolusi() }) {
    val uiState by viewModel.uiState.collectAsState()

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Solusi 3: Todo App dengan ViewModel")
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = uiState.input,
                onValueChange = viewModel::onInputChange,
                label = { Text("Todo") },
                modifier = Modifier.weight(1f)
            )
            Button(onClick = viewModel::addTodo, enabled = uiState.input.isNotBlank()) {
                Text("Tambah")
            }
        }
        LazyColumn(modifier = Modifier.fillMaxWidth().weight(1f)) {
            items(uiState.todos, key = { it.id }) { todo ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(checked = todo.done, onCheckedChange = { viewModel.toggleTodo(todo.id) })
                    Text(todo.text)
                }
            }
        }
    }
}
