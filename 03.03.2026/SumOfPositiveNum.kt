fun main() {
    val numbers = listOf(-5, 10, -2, 8, 0)
    var sum = 0
    for (n in numbers) {
        if (n > 0) {
            sum += n
        }
    }
    println("Sum of positive numbers: $sum")
}