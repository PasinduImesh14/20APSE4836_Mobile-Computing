fun main() {
    val correctAnswer = 7
    var guess = 0
    while (guess != correctAnswer) {
        print("Guess a number between 1 and 10: ")
        guess = readLine()?.toIntOrNull() ?: 0
    }
    println("Correct!")
}