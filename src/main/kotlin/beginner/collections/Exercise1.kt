package beginner.collections

fun main() {
    val greenNumbers = listOf(11, 12, 13)
    val redNumbers = listOf(17123, 2)
    val totalCount = greenNumbers.count() + redNumbers.count()
    println(totalCount)
}