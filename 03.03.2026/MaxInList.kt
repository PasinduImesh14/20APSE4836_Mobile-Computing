fun main() {
    val numbers = listOf(10, 55, 2, 89, 4)
    var max = numbers[0]
    for (n in numbers) {
        if (n > max) {
            max = n
        }
    }
    println("The largest number is: $max")
}