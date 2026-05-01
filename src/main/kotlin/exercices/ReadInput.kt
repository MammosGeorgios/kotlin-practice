package gr.mammos.practice.exercices

fun readInput() {
    print("Enter a text: ")
    val input = readLine()

    input?.let {
        println(it)
    }

}

fun readNumber() {
    print("Enter a text: ")
    val input = readLine()
    val number = input?.toIntOrNull()
    // handle possible null with pattern matching
    when (number) {
        null -> println("Not a number")
        is Int -> println("Number given: $number")
    }

}

fun isEvenNumber() {
    print("Enter a text: ")
    val input = readln()
    val number = input.toIntOrNull() ?: 0 // ?: will assign a default value if we have null
    val isEven =
        number.rem(2) == 0 // same as number % 2, but with rem we can also do number?.rem(2)

    println("$input isEven: $isEven")
}

// Super cool, we can extend existing types with additional methods!
fun Int.isEven() = this % 2 == 0
fun Int.isOdd() = this % 2 != 0

fun isEvenNumberWithPatternMatching() {
    print("Enter a text: ")
    val input = readln()
    val number = input.toIntOrNull()

    when {
        number == null -> println("Not a number")
        number.isEven() -> println("Even Number given: $number")
        number.isOdd() -> println("Odd Number given: $number")
    }
}

fun isEvenNumberWithIfStatement() {
    print("Enter a text: ")
    val input = readln()
    val number = input.toIntOrNull() ?: 0
    val numberType = if (number.isEven()) "even" else "odd"
    println("$number is $numberType")

}