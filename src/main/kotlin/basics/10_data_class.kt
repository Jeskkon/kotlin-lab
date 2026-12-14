data class User(
    val name: String,
    private val password: String,
){
    fun hidePassword() = "*".repeat(password.length)
}

fun main(){
    val user = User("Alex", "124 44")
    println(user.hidePassword())
}