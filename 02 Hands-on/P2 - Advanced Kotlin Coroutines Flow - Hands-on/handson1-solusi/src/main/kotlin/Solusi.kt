import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking

suspend fun fetchUserProfileSolusi(userId: String): String {
    delay(1000)
    return "User: John Doe (ID: $userId)"
}

suspend fun fetchUserPostsSolusi(userId: String): List<String> {
    delay(800)
    return listOf("Post 1", "Post 2", "Post 3")
}

fun main() = runBlocking {
    val startTime = System.currentTimeMillis()

    val profile = async { fetchUserProfileSolusi("user-1") }
    val posts = async { fetchUserPostsSolusi("user-1") }

    println(profile.await())
    println("Posts: ${posts.await()}")

    val endTime = System.currentTimeMillis()
    println("Waktu: ${endTime - startTime}ms")
}
