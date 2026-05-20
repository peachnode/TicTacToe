fun main() {
    val ship1 = readln().split(" ")
    val ship2 = readln().split(" ")
    val ship3 = readln().split(" ")

    val occupiedRows = listOf(ship1[0].toInt(), ship2[0].toInt(), ship3[0].toInt())
    val occupiedColumns = listOf(ship1[1].toInt(), ship2[1].toInt(), ship3[1].toInt())

    val availableRows = mutableListOf<Int>()
    val availableColumns = mutableListOf<Int>()

    for (i in 1..5) {
        if (i !in occupiedRows) {
            availableRows.add(i)
        }
        if (i !in occupiedColumns) {
            availableColumns.add(i)
        }
    }

    println(availableRows.joinToString(" "))
    println(availableColumns.joinToString(" "))
}
