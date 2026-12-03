import kotlin.reflect.full.memberProperties

data class Product(val nama: String, val harga: Int)

fun main() {
    val product = Product("Kopi Susu", 18000)
    val productClass = product::class

    println("Kelas: ${productClass.simpleName}")
    println("Properties:")
    productClass.memberProperties.forEach { property ->
        println("- ${property.name}")
    }
}
