package com.itera.pam.p5.solusi

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import kotlinx.serialization.Serializable

@Serializable
private data object ItemListRoute

@Serializable
private data class ItemDetailRoute(val itemId: Int)

private data class ItemSolusi(val id: Int, val name: String)

private val itemsSolusi = listOf(
    ItemSolusi(1, "Buku Kotlin"),
    ItemSolusi(2, "Laptop"),
    ItemSolusi(3, "Headphone")
)

@Composable
fun Handson2ScreenSolusi() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = ItemListRoute) {
        composable<ItemListRoute> { HomeListSolusi(navController) }
        composable<ItemDetailRoute> { entry ->
            val route = entry.toRoute<ItemDetailRoute>()
            DetailItemSolusi(navController, route.itemId)
        }
    }
}

@Composable
private fun HomeListSolusi(navController: NavHostController) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Daftar Item")
        itemsSolusi.forEach { item ->
            Button(onClick = { navController.navigate(ItemDetailRoute(item.id)) }) {
                Text(item.name)
            }
        }
    }
}

@Composable
private fun DetailItemSolusi(navController: NavHostController, itemId: Int) {
    val item = itemsSolusi.find { it.id == itemId }
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Detail Item")
        Text("ID: $itemId")
        Text("Nama: ${item?.name ?: "(tidak ditemukan)"}")
        Button(onClick = { navController.popBackStack() }) { Text("< Kembali") }
    }
}
