
sealed interface PaymentResult{
    data class Success(val amount: Int): PaymentResult
    data class Declined(val reason: String): PaymentResult
    data object Pending: PaymentResult
}
fun describe(result: PaymentResult): String = when (result) {
    is PaymentResult.Success -> "Paid: ${result.amount}"
    is PaymentResult.Declined -> "Declined: ${result.reason}"
    is PaymentResult.Pending -> "Waiting"
}


//--------------------------------------------------------------
sealed interface Payment
data class Success(val amount: Int) : Payment // moved outside
data class Declined(val reason: String) : Payment
data class Error(val reason: String) : Payment

fun describe1(result: Payment): String = when (result) {
    is Success -> "Success: ${result.amount}" // prefix Payment is dropped
    is Declined -> "Declined: ${result.reason}"
    is Error -> "Error: ${result.reason}"
}
//--------------------------------------------------------------

fun main(){
    val results = listOf(
        PaymentResult.Success(100),
        PaymentResult.Declined("no funds"),
        PaymentResult.Pending
    )

    println(results[0])
    println(PaymentResult.Pending)

    for (result in results){
        println(describe(result))
    }
}