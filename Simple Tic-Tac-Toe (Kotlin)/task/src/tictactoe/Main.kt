package tictactoe
fun win(player: Char, grid: MutableList<MutableList<Char>>): Boolean {
    for(row in 0..2) {
        if(grid[row][0] == player && grid[row][1]== player && grid[row][2] == player) {
            println("Case 0")
            return true
        }
    }
    for(col in 0..2) {
        if(grid[0][col] == player && grid[1][col]== player && grid[2][col] == player) {
            println("Case 1")
            return true
        }
    }
    if (grid[0][0] == player && grid[1][1] == player && grid[2][2] == player) {
        println("Case 2")
        return true
    }
    if (grid[0][2] == player && grid[1][1] == player && grid[2][0] == player) {
        println("Case 3")
        return true
    }

    return false


}
fun finished(grid: MutableList<MutableList<Char>>): Boolean {
    for(row in 0..2) {
        for(col in 0..2) {
            if(grid[row][col] == ' ') {
                return false
            }
        }
    }
    return true
}
fun impossible(grid: MutableList<MutableList<Char>>, winO: Boolean, winX: Boolean): Boolean {
    var o = 0
    var x = 0
    if(winO && winX) {
        return true
    }
    for(row in 0..2) {
        for(col in 0..2) {
            if(grid[row][col] == 'X') x++
            if(grid[row][col] == 'O') o++
        }
    }
    if(x-o > 1 || o-x > 1) return true
    return false

}
fun grid(input: String): MutableList<MutableList<Char>> {
    val grid = mutableListOf(
        mutableListOf(input[0], input[1], input[2]),
        mutableListOf(input[3], input[4], input[5]),
        mutableListOf(input[6], input[7], input[8]),
    )
    return grid
}
fun printGrid(grid: MutableList<MutableList<Char>>) {
    println("---------")
    for(row in 0..2) {
        print("| ")
        for(col in 0..2) {
            print(grid[row][col] + " ")
        }
        println("|")
    }
    println("---------")

}
fun evaluate(grid: MutableList<MutableList<Char>>): Boolean {
    val winO = win('O', grid)
    val winX = win('X', grid)
    if(impossible(grid, winO, winX)) {
        println("Impossible")
        return true
    }
    else if (winO) {
        println("O wins")
        return true
    }
    else if (winX) {
        println("X wins")
        return true
    }
    else if(!finished(grid)) {
        println("Game not finished\n")
        return false
    }
    else {
        println("Draw")
        return true

    }

}
fun position(row: Int, column: Int, grid: MutableList<MutableList<Char>>, currentPlayer: Char):Boolean {
    if(!((row == 0 || row == 1 || row == 2 ) && (column == 0 || column == 1 || column == 2))){
        println("You should enter numbers!")
        return true
    }else if (grid[row][column] != ' ' ){
        println("This cell is occupied! Choose another one!")
        return true
    }else{
        grid[row][column] = currentPlayer
        return false
    }
}
fun main() {
    val input = "         "
    val grid = grid(input)
    printGrid(grid)
    var currentPlayer = 'X'
    var finished = false
    while(!finished){
        var noValidPosition = true
        while(noValidPosition){
            val position = readln().split(" ")
            val row = position[0].toInt() - 1
            val column = position[1].toInt() - 1
            noValidPosition = position(row, column, grid, currentPlayer)
        }
        if (currentPlayer == 'X') currentPlayer = 'O' else currentPlayer = 'X'
        printGrid(grid)
        finished = evaluate(grid)
    }


    //evaluate(grid)





}