package gr.mammos.practice.arrays

fun arraysIntro() {
    val favoriteNumbers = intArrayOf(1, 2, 3, 4, 5)
    println("FavoriteNumbers: $favoriteNumbers")
    println("FavoriteNumbers contentToString: ${favoriteNumbers.contentToString()}")

    println(favoriteNumbers[0]) // can also use favoriteNumbers.get()

    println(favoriteNumbers.getOrNull(5)) // Avoid outOfBounds
    println(
        favoriteNumbers.getOrElse(
            5,
            { 69 })
    ) // Don't understand yet why getOrElse(5,69) doesn't work...

    println("Give an index:")
    val input = readln()
    val inputAsNumber = input.toIntOrNull();

    when (inputAsNumber) {
        null -> println("No index given")
        in 0..favoriteNumbers.lastIndex -> println("Favorite number is ${favoriteNumbers[inputAsNumber]}")
        // last index basically returns favoriteNumbers.size - 1. We use it since in a..b is a <= x <= b
        // we can further simplify this check with "in favoriteNumbers.indices", which does the exact same thing
        else -> println("Invalid input")
    }

}

fun addElementToArray(){
    // we can't modify existing array, we always get a new array, but the syntax is very pretty

    val myArray = intArrayOf(1, 2, 3, 4, 5)
    println(myArray)
    println(myArray.contentToString())

    val mySecondArray = myArray + 6
    println(mySecondArray) // different object
    println(mySecondArray.contentToString())

    val myThirdArray = myArray
    println(myThirdArray) // same as first array

    val myFourthArray = arrayOf(1, 2, 3, 4, 5) // more  generic way to create an array

}