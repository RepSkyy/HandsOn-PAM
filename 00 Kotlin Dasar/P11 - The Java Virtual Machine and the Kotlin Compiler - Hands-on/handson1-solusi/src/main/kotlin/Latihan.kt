inline fun <reified T> isType(value: Any): Boolean = value is T

fun main() {
    println(isType<String>("Hello"))
    println(isType<Int>("Hello"))
    println(isType<String>(123))
}
