package gr.mammos.practice.loops

fun readNumbersInLoop() {

    println("How many numbers do you want to input? :")
    val amountOfNumbers = readln().toIntOrNull() ?: 0

    var myNumbers = intArrayOf()
    for (i in 1..amountOfNumbers) {
        println("Give me next number:")
        readln().toIntOrNull()?.let { myNumbers += it }

    }

//   The following can work as well (and intellij recommend this since we don't use i in the loop)
//    (1..amountOfNumbers).forEach { _ ->
//        println("Give me next number:")
//        readln().toIntOrNull()?.let { myNumbers += it }
//    }

    // we can use while as well

    // We have various premade methods for arrays and lists
    println("Count of numbers: ${myNumbers.size}")
    println("Sum of numbers: ${myNumbers.sum()}")
    println("Average: ${myNumbers.average()}")
    println("Maximum: ${myNumbers.max()}")
    println("Minimum: ${myNumbers.min()}")

}