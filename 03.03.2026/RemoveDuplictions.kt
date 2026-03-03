fun main() {
    val numbers = listOf(1, 2, 2, 3, 4, 4, 5)
    val uniqueList = mutableListOf<Int>()
    for (n in numbers) {
        if (n !in uniqueList) {
            uniqueList.add(n)
        }
    }
    println("Unique list: $uniqueList")
}