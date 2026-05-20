fun main() {
    // put your code here
    val input = readln()
    for (letter in 'a'..'z'){
        if(letter.toString() == input)return
        else print(letter)
    }
}