package com.itera.pam.p9.solusi

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p9.hasCameraPermission

@Composable
fun Handson2ScreenSolusi() {
    val izinDiberikan = hasCameraPermission()

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Solusi 2: Permission Check")
        Text("Status izin kamera: ${if (izinDiberikan) "DIBERIKAN" else "BELUM DIBERIKAN"}")
        Text(if (izinDiberikan) "Aplikasi dapat mengakses kamera." else "Izin kamera belum diberikan.")
        Button(onClick = { /* Request izin native sengaja di luar cakupan latihan. */ }) {
            Text("Simulasikan Minta Izin")
        }
    }
}
