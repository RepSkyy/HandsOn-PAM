package com.itera.pam.p6.solusi

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.weight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

@Composable
fun Handson3ScreenSolusi() {
    val holder = remember { UserListStateHolderSolusi() }
    val state by holder.state.collectAsState()
    val scope = rememberCoroutineScope()

    LaunchedEffect(holder) { holder.load() }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Solusi 3: Loading/Error UI")
        when (val current = state) {
            UserUiStateSolusi.Loading -> CircularProgressIndicator()
            is UserUiStateSolusi.Success -> LazyColumn(modifier = Modifier.weight(1f)) {
                items(current.users, key = { it.id }) { user ->
                    Column(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
                        Text(user.name)
                        Text(user.email)
                    }
                }
            }

            is UserUiStateSolusi.Error -> Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(current.pesanUntuk, modifier = Modifier.weight(1f))
                Button(onClick = { scope.launch { holder.load() } }) { Text("Coba Lagi") }
            }
        }
    }
}
