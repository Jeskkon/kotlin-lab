fun ifs(s: Boolean){
    var state = s

    if (state){
        println("if")
    }
    else println("else")

    state = !state

    if (state){
        println("if")
    }
    else println("else")

    fun show(state: Boolean) = if(state) println("if") else println("else")  // :)
    show(state)
    show(!state)

}

fun whens(){
    fun statusText(code: Int): String = when (code) {
        200 -> "OK"
        201 -> "Created"
        301,302 -> "Redirect"
        in 400..499 -> "Client error"
        in 500..599 -> "Server error"
        else -> "Unknown"
    }

    fun describe(x:Any):String = when(x) {
        is Int -> "Int: $x"
        is String -> "String of length ${x.length}"
        is Boolean -> "Boolean: $x"
        else -> "Unknown type"
    }

    fun grade(score:Int): String = when{
        score >= 90 -> "A"
        score >= 75 -> "B"
        score >= 50 -> "C"
        else -> "F"
    }

    println(statusText(200))
    println(describe(true))
    println(grade(2200))
}

fun loops(){
    for(c in "Hello World!"){
        print(c)
    }
    println()

    val names = listOf("Alex", "John", "Ben")
    for (name in names){
        print("$name ")
    }
    println()

    names.forEach{println(it)}

    for(i in 0.."Hello Wor".length){
        print("$i ")
    }
    println()

    for(i in 10 downTo 0 step 2){
        print("$i ")
    }
    println()

    var i = 0
    while(i<10){
        i++
        print("$i ")
    }
    println()
}

fun main(){
    ifs(true)
    whens()
    loops()
}