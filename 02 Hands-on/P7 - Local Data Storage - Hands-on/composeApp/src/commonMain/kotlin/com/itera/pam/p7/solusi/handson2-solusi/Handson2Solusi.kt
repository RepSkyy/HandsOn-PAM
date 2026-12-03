package com.itera.pam.p7.solusi

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import com.itera.pam.p7.db.AppDatabase
import com.itera.pam.p7.db.Catatan
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow

class CatatanRepositorySolusi(private val database: AppDatabase) {
    fun getAll(): Flow<List<Catatan>> = database.catatanQueries
        .selectAll()
        .asFlow()
        .mapToList(Dispatchers.Default)

    fun tambah(judul: String, isi: String) {
        database.catatanQueries.insertCatatan(judul, isi)
    }

    fun hapus(id: Long) {
        database.catatanQueries.deleteById(id)
    }
}

@Composable
fun Handson2ScreenSolusi(database: AppDatabase) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Solusi 2: SQLDelight Repository")
        Text("CatatanRepositorySolusi menyediakan getAll() berbasis Flow, tambah(), dan hapus().")
        Text("Gunakan menu Solusi 3 untuk mencoba CRUD catatan dari UI.")
    }
}
