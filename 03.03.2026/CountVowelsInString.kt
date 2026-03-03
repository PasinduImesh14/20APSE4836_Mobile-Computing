fun main() {
    val input = "mobile computing"
    val vowels = "aeiouAEIOU"
    var count = 0
    for (char in input) {
        if (char in vowels) {
            count++
        }
    }
    println("Vowel count: $count")
}