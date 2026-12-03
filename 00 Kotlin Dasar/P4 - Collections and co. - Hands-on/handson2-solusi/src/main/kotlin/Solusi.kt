// Hands-on 2: Grouping & Aggregation
// Hitung total nominal transaksi per kategori dan buat index berdasarkan ID.

data class Transaksi(val id: String, val kategori: String, val nominal: Int)

fun totalPerKategori(transaksi: List<Transaksi>): Map<String, Int> =
    transaksi
        .groupBy { it.kategori }
        .mapValues { (_, transaksiKategori) ->
            transaksiKategori.sumOf { it.nominal }
        }

fun transaksiById(transaksi: List<Transaksi>): Map<String, Transaksi> =
    transaksi.associateBy { it.id }

fun main() {
    val transaksi = listOf(
        Transaksi("TRX01", "Makanan", 50_000),
        Transaksi("TRX02", "Transportasi", 20_000),
        Transaksi("TRX03", "Makanan", 35_000),
        Transaksi("TRX04", "Hiburan", 100_000),
        Transaksi("TRX05", "Transportasi", 15_000)
    )

    println("Total per kategori: ${totalPerKategori(transaksi)}")
    // Expected: {Makanan=85000, Transportasi=35000, Hiburan=100000}

    val byId = transaksiById(transaksi)
    println("Cari TRX03: ${byId["TRX03"]}")
    // Expected: Transaksi(id=TRX03, kategori=Makanan, nominal=35000)
}
