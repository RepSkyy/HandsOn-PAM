data class Tiket(val nama: String, val umur: Int)

fun parseTiket(input: String): Tiket {
    val bagian = input.split("/")
    require(bagian.size == 2) { "Format harus 'nama/umur', diterima: $input" }

    val nama = bagian[0]
    val umur = try {
        bagian[1].toInt()
    } catch (exception: NumberFormatException) {
        error("Umur tidak valid: ${bagian[1]}")
    }

    require(nama.isNotBlank()) { "Nama tidak boleh kosong" }
    require(umur >= 0) { "Umur tidak boleh negatif" }

    return Tiket(nama, umur)
}

fun main() {
    val inputs = listOf("Budi/25", "Siti/17", "format-salah", "Andi/bukan-angka", "/30")

    for (input in inputs) {
        try {
            println(parseTiket(input))
        } catch (exception: IllegalArgumentException) {
            println("Input tidak valid: ${exception.message}")
        } catch (exception: IllegalStateException) {
            println("Kesalahan data: ${exception.message}")
        }
    }
}
