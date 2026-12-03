import com.sun.net.httpserver.HttpServer
import java.net.InetSocketAddress

data class User(val id: Int, val name: String)

val users = listOf(
    User(1, "Andi"),
    User(2, "Budi"),
    User(3, "Citra")
)

private fun String.toJsonString(): String = buildString {
    append('"')
    for (character in this@toJsonString) {
        when (character) {
            '"' -> append("\\\"")
            '\\' -> append("\\\\")
            '\b' -> append("\\b")
            '\u000C' -> append("\\f")
            '\n' -> append("\\n")
            '\r' -> append("\\r")
            '\t' -> append("\\t")
            else -> if (character.code < 0x20) {
                append("\\u%04x".format(character.code))
            } else {
                append(character)
            }
        }
    }
    append('"')
}

fun usersToJson(users: List<User>): String = users.joinToString(
    separator = ",",
    prefix = "[",
    postfix = "]"
) { user -> "{\"id\":${user.id},\"name\":${user.name.toJsonString()}}" }

fun main() {
    val server = HttpServer.create(InetSocketAddress("0.0.0.0", 8080), 0)

    server.createContext("/users") { exchange ->
        if (exchange.requestURI.path != "/users") {
            val body = "Not Found".toByteArray(Charsets.UTF_8)
            exchange.sendResponseHeaders(404, body.size.toLong())
            exchange.responseBody.use { it.write(body) }
            return@createContext
        }
        if (exchange.requestMethod != "GET") {
            exchange.sendResponseHeaders(405, -1)
            exchange.close()
            return@createContext
        }

        val body = usersToJson(users).toByteArray(Charsets.UTF_8)
        exchange.responseHeaders.set("Content-Type", "application/json")
        exchange.sendResponseHeaders(200, body.size.toLong())
        exchange.responseBody.use { it.write(body) }
    }

    server.start()
    println("Server berjalan di http://localhost:8080 — coba: curl http://localhost:8080/users")

    try {
        Thread.sleep(10_000)
    } finally {
        server.stop(0)
    }
    println("Server dihentikan")
}
