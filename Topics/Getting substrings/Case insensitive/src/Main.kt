import java.util.Locale
import java.util.Locale.getDefault

fun main() {
    // put your code here
    val first = readln()
    val second = readln()
    if(first.lowercase() == second.lowercase()) {
        println(true)
    }else{
        println(false)
    }
}