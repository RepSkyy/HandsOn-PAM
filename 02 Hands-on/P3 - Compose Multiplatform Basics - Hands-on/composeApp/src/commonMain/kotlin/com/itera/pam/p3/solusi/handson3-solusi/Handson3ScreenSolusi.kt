package com.itera.pam.p3.solusi

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

data class ProdukSolusi(val nama: String, val harga: String, val warna: Color)

private val daftarProdukSolusi = listOf(
    ProdukSolusi("Produk 1", "Rp 100.000", Color(0xFF009688)),
    ProdukSolusi("Produk 2", "Rp 250.000", Color(0xFF9C27B0)),
    ProdukSolusi("Produk 3", "Rp 75.000", Color(0xFF4CAF50))
)

@Composable
fun ProdukItemSolusi(produk: ProdukSolusi) {
    Card(modifier = Modifier.fillMaxWidth().padding(8.dp)) {
        Row(modifier = Modifier.padding(8.dp)) {
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .background(produk.warna)
            )
            Column(modifier = Modifier.padding(start = 12.dp)) {
                Text(produk.nama, style = MaterialTheme.typography.titleMedium)
                Text(produk.harga, color = Color.Gray)
            }
        }
    }
}

@Composable
fun Handson3ScreenSolusi() {
    Column {
        daftarProdukSolusi.forEach { produk ->
            ProdukItemSolusi(produk)
        }
    }
}
