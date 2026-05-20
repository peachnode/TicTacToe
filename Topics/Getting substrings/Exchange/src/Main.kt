fun main() {
    // put your code here
    val input = readln()
    val output = input[input.length-1] + input.substring(1, input.length-1) + input[0]
    println(output)
}