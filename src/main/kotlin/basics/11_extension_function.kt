fun String.hidePassword() = "*".repeat(this.length)

fun main(){
    val password = "12fhjasuas"
    println(password.hidePassword())
}