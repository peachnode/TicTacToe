fun main() {
    // put your code here
    val input = readln()
    for (letter in 'a'..'z'){
        if(letter.toString() in input)continue
        else print(letter)
    }
}