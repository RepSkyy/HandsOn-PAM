import kotlin.reflect.full.memberProperties
import kotlin.reflect.jvm.javaField

@Target(AnnotationTarget.FIELD)
@Retention(AnnotationRetention.RUNTIME)
annotation class Required

data class RegistrasiForm(
    @Required val nama: String,
    @Required val email: String,
    val alamat: String?
)

fun validate(obj: Any): List<String> {
    val gagal = mutableListOf<String>()

    obj::class.memberProperties.forEach { property ->
        val isRequired = property.javaField?.getAnnotation(Required::class.java) != null
        if (!isRequired) return@forEach

        val value = property.getter.call(obj)
        if (value == null || (value is String && value.isBlank())) {
            gagal += property.name
        }
    }

    return gagal
}

fun main() {
    val formValid = RegistrasiForm("Siti", "siti@mail.com", null)
    println("Form valid -> gagal: ${validate(formValid)}")

    val formInvalid = RegistrasiForm("", "budi@mail.com", "Jl. Merdeka")
    println("Form invalid -> gagal: ${validate(formInvalid)}")
}
