import com.sun.tools.javac.tree.TreeInfo.symbol

fun main() {
    // write your code here
    val input = readln()
    val reqs = input.split(" ")
    val password = mutableListOf<Char>()
    var upper = '\u0041'
    var lower = '\u0061'
    var digit ='\u0030'
    val a = reqs[0].toInt()
    val b = reqs[1].toInt()
    val c = reqs[2].toInt()
    val n = reqs[3].toInt()
    for(i in 0..< a) {
        password.add(upper)
        upper++
        if(upper > '\u0041' + 25) upper = '\u0041'
    }
    for(i in 0..< b) {
        password.add(lower)
        lower++
        if(lower > '\u0061' + 25) lower = '\u0061'
    }

    while(password.size < n) {
        password.add(digit)
        digit++
        if(digit > '\u0030' + 8) digit = '\u0030'
    }

    println(password.joinToString(separator = ""))
}