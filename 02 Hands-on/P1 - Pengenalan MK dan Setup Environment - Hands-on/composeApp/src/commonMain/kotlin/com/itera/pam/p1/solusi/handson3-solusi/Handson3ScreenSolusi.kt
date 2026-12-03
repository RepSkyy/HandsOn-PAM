package com.itera.pam.p1.solusi

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p1.getPlatformName

@Composable
fun Handson3ScreenSolusi() {
    Card(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Kartu Profil", style = MaterialTheme.typography.titleLarge)
            Text("Nama: Mahasiswa ITERA")
            Text("NIM: 0000000000")
            Row {
                Text("Platform: ")
                Text(getPlatformName())
            }
        }
    }
}
