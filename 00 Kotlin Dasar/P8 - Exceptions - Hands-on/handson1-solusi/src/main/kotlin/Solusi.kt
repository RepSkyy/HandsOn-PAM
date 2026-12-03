fun safeDivide(a: Int, b: Int): Int = try {
    a / b
} catch (exception: ArithmeticException) {
    println("Tidak dapat membagi dengan nol: ${exception.message}")
    0
} finally {
    println("safeDivide($a, $b) selesai diproses")
}

fun main() {
    println("Hasil 1: ${safeDivide(10, 2)}")
    println("Hasil 2: ${safeDivide(10, 0)}")
    println("Hasil 3: ${safeDivide(9, 3)}")
}
