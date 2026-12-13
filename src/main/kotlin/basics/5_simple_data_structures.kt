
fun arrays() {
    val array: Array<String> = arrayOf("one", "two", "three")

    println(array[1])
    println(array) //[Ljava.lang.String;@4dc63996 array doesn't have toString()

    listOf(1, 2, 3, 5).toTypedArray()
}

fun lists(){
    val months1 = listOf("January", "February", "March") // immutable list
    // months[2] = "April" // error: No 'set' operator method providing array access

    val months2 = mutableListOf("January", "February", "March") // mutable list
    months2[2] = "April" // works

    println(months1)
    println(months2)
    println(listOf("April", "May", "June"))
}

fun sets(){
    val months = setOf("January", "February", "March", "January") // only unique values

    println(months) // [January, February, march]

    println("March" in months)
    println("November" in months)
}

fun maps(){
    val months = mapOf(
        1 to "January",
        "2" to "February",
        "Third" to "March"
    )
    println(months)
    println(months[1]) // January
    println(months[2]) // null
    println(months["Third"]) // March
}

fun main(){
    lists()
    arrays()
    sets()
    maps()
}