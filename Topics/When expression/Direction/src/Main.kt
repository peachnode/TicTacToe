fun main() {
    // write your code here
    val directions = readln()
    when (directions) {
        "1", "up" -> println("move up")
        "2", "down" -> println("move down")
        "3", "left" -> println("move left")
        "4", "right" -> println("move right")
        "0", "stay" -> println("do not move")
        else -> println("error!")
    }
}