
fun printText(text:String){
    println(text)
}

fun getText():String { //return value String
    return "Hello Kotlin!"
}

// fun getText() = "Hello World!"  //short form

fun main(){
    printText("Hello World!")
    printText(getText())
}