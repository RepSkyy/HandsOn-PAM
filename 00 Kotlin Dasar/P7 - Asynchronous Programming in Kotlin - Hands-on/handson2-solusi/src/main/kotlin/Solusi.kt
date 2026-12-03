import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

suspend fun writeAccessLog(message: String) {
    delay(500)
    println("[LOG] $message")
}

suspend fun calculateTotalPrice(prices: List<Int>): Int {
    delay(700)
    return prices.sum()
}

fun main() = runBlocking {
    val prices = listOf(15000, 25000, 10000)
    val logJob = launch { writeAccessLog("Checkout dimulai") }
    val totalPrice = async { calculateTotalPrice(prices) }

    println("Total belanja: Rp${totalPrice.await()}")
    logJob.join()
}
