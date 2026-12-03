import com.sun.net.httpserver.HttpExchange
import com.sun.net.httpserver.HttpServer
import java.net.InetSocketAddress

private fun HttpExchange.respond(status: Int, body: ByteArray) {
    sendResponseHeaders(status, if (body.isEmpty()) -1 else body.size.toLong())
    if (body.isNotEmpty()) {
        responseBody.use { it.write(body) }
    } else {
        close()
    }
}

fun main() {
    val server = HttpServer.create(InetSocketAddress("0.0.0.0", 8080), 0)

    server.createContext("/echo") { exchange ->
        if (exchange.requestURI.path != "/echo") {
            exchange.respond(404, "Not Found: ${exchange.requestURI.path}".toByteArray(Charsets.UTF_8))
            return@createContext
        }
        if (exchange.requestMethod != "POST") {
            exchange.respond(405, ByteArray(0))
            return@createContext
        }

        val requestBytes = exchange.requestBody.use { it.readBytes() }
        exchange.respond(200, requestBytes)
    }

    server.createContext("/") { exchange ->
        val body = "Not Found: ${exchange.requestURI.path}".toByteArray(Charsets.UTF_8)
        exchange.respond(404, body)
    }

    server.start()
    println("Server berjalan di http://localhost:8080")
    println("Coba: curl -X POST -d 'halo dunia' http://localhost:8080/echo")
    println("Coba: curl -i http://localhost:8080/tidak-ada")

    try {
        Thread.sleep(10_000)
    } finally {
        server.stop(0)
    }
    println("Server dihentikan")
}
