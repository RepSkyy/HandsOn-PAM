import java.util.Properties

fun main() {
    val inputStream = checkNotNull(
        object {}.javaClass.classLoader.getResourceAsStream("app.properties")
    ) { "app.properties tidak ditemukan di classpath" }

    val properties = Properties().apply {
        inputStream.use(::load)
    }

    println("Nama aplikasi: ${properties.getProperty("app.name")}")
    println("Versi: ${properties.getProperty("app.version")}")
}
