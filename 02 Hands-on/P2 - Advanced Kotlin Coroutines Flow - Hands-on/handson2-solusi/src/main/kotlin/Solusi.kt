import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.runBlocking
import kotlin.random.Random

fun temperatureSensorSolusi() = flow {
    repeat(10) {
        delay(500)
        emit(Random.nextInt(20, 40))
    }
}

fun main() = runBlocking {
    temperatureSensorSolusi()
        .filter { temperature -> temperature > 30 }
        .map { temperature -> "⚠️ WARNING: Suhu tinggi terdeteksi: ${temperature}°C" }
        .collect { warning -> println(warning) }
}
