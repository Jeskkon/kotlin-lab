fun normalize(list: List<String?>): List<String> = list
    .filterNotNull()
    .map{ it -> it.lowercase().replaceFirstChar { it.uppercaseChar() }}

fun Iterable<String?>.normalize1():List<String> = this
    .mapNotNull {word -> word?.lowercase()?.replaceFirstChar { it.uppercase() }}

fun main(){
    val list = listOf("hellO wOrlD", null, "fRom", null, "kOtlin")
    val a = normalize(list)
    println(a)

    val list2 = listOf("hellO wOrlD", null, "fRom", null, "kOtlin")
    println(list2.normalize1())
}