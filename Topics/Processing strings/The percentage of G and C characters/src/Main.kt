fun main() {
    // write your code here
    val input = readln()
    var g = 0
    var c = 0
    for (ch in input) {
        if (ch.lowercase() == "g") g++
        else if (ch.lowercase() == "c") c++

    }

    val result =  (g+c).toDouble()/ input.length *100  // correct
    println("$result")
}