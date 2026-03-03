fun main() {
    val original = listOf("Apple", "Banana", "Cherry")
    val reversed = mutableListOf<String>()
    for (i in original.size - 1 downTo 0) {
        reversed.add(original[i])
    }
    println("Reversed list: $reversed")
}