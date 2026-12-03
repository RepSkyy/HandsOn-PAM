package com.itera.pam.p5.solusi

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

private data class ItemSolusi(val id: Int, val name: String)

private val itemsSolusi = listOf(
    ItemSolusi(1, "Buku Kotlin"),
    ItemSolusi(2, "Laptop"),
    ItemSolusi(3, "Headphone")
)

@Composable
fun Handson2ScreenSolusi() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "home") {
        composable("home") { HomeListSolusi(navController) }
        composable(
            route = "detail/{itemId}",
            arguments = listOf(navArgument("itemId") { type = NavType.IntType })
        ) { entry ->
            val itemId = entry.arguments?.getInt("itemId") ?: -1
            DetailItemSolusi(navController, itemId)
        }
    }
}

@Composable
private fun HomeListSolusi(navController: NavHostController) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Daftar Item")
        itemsSolusi.forEach { item ->
            Button(onClick = { navController.navigate("detail/${item.id}") }) {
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
