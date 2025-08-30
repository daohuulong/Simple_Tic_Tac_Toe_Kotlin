package tictactoe

import java.util.Scanner
import kotlin.math.abs

val determiner = ' '

fun main() {
    // write your code here
    val scanner = Scanner(System.`in`)
    var initBoard = determiner.toString().repeat(9)
    drawBoard(initBoard)

    var status = 4;
    do {
        val crrPlayer = if (status == 4) 'X' else 'O'
        initBoard = getInput(scanner, initBoard, crrPlayer)
        drawBoard(initBoard)
        status = checkStatus(initBoard)
    } while (status == 4 || status == 5)
    drawBoardStatus(status)

    scanner.close()
}

fun getInput(scanner: Scanner, initBoard: String, player: Char) : String {

    var validMove = false
    var firstMoveX = -1
    var firstMoveY = -1
    var inputStatus = -1;
    while (!validMove) {
        firstMoveX = -1
        firstMoveY = -1
        try {
            val line = scanner.nextLine()
            val input = line.split(" ")
            firstMoveX = input[0].toInt() - 1
            firstMoveY = input[1].toInt() - 1
            inputStatus = checkValidInput(initBoard, firstMoveX, firstMoveY)
            validMove = (inputStatus == 3)
        } catch (e: Exception) {
            inputStatus = 0
        }
        printInputMessage(inputStatus)
    }
    val sb = StringBuilder()
    for(i in 0..8)
        if (i == (firstMoveX * 3 + firstMoveY))
            sb.append(player)
        else
            sb.append(initBoard[i])
    return sb.toString()
}

fun drawBoardStatus(status: Int) {
    when (status) {
        0 -> println("Impossible")
        1 -> println("X wins")
        2 -> println("O wins")
        4 -> println("Game not finished")
        5 -> println("Game not finished")
        else -> println("Draw")
    }
}

fun checkValidInput(board: String, firstMoveX : Int, firstMoveY : Int) : Int {
    return if (firstMoveX in 0..2 && firstMoveY in 0..2) {
        if (board[firstMoveX * 3 + firstMoveY] == determiner) {
            3
        } else {
            2
        }
    } else {
        1
    }
}

fun printInputMessage(status: Int) {
    when (status) {
        0 -> println("You should enter numbers!")
        1 -> println("Coordinates should be from 1 to 3!")
        2 -> println("This cell is occupied! Choose another one!")
    }
}

fun drawBoard(line: String) {
    println("---------")
    for(i in 0..2) {
        print("|")
        for (j in 0..2)
            print("" + determiner + line[i * 3 + j])
        println(" |")
    }
    println("---------")
}

fun checkWin(line: String, symbol: Char) : Boolean {
   return (line[0] == symbol && line[0] == line[1] && line[0] == line[2])
       || (line[3] == symbol && line[3] == line[4] && line[3] == line[5])
       || (line[6] == symbol && line[6] == line[7] && line[6] == line[8])
       || (line[0] == symbol && line[0] == line[3] && line[0] == line[6])
       || (line[1] == symbol && line[1] == line[4] && line[1] == line[7])
       || (line[2] == symbol && line[2] == line[5] && line[2] == line[8])
       || (line[0] == symbol && line[0] == line[4] && line[0] == line[8])
       || (line[2] == symbol && line[2] == line[4] && line[2] == line[6])
}

fun checkStatus(line: String) : Int {
    //check impossible
    val countX = line.count({ c -> c == 'X' })
    val countO = line.count({c -> c=='O'})
    if (abs(countX - countO) > 1)
        return 0

    val isXWin = checkWin(line, 'X')
    val isOWin = checkWin(line, 'O')

    if (isXWin && isOWin) {
        return 0
    }
    if (isXWin)
        return 1
    if (isOWin)
        return 2
    if (line.contains(determiner))
        return if( countX > countO) 5 else 4
    return 3
}
