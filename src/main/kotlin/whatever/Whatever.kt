package gr.mammos.practice.whatever

import java.math.BigDecimal


fun myVariables() {
    // Define value x = 5;
    val x = 5

    // Following code is not allowed, since we defined x as a value, instead we need to use var if we need mutability
    //    x += 1

    var y = 10
    y += 1

    println("x = $x, y = $y")
}

fun myTypes() {
    val x: Byte = 5
    val y: Float = 5.5f

    //  Float -> 32bit
    //  Double -> 64bit

    println("x = $x, y = $y")

    val myBigDecimal = BigDecimal("123.456")
    println("myBigDecimal = $myBigDecimal")

    val bool = true
    println("bool = $bool")
}

fun strings() {
    var str = "Hello, World!"
    println(str)

    str += "!"

    println(str)
}