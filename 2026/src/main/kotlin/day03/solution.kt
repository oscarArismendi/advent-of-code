package com.example.day03

import java.io.File

fun main() {
    val fileName = "src/main/kotlin/day03/inputEasy.txt"
    val lines = File(fileName).readLines().toList()
    val mode = readln().trim().toInt() // Read user input to determine which part to run
    val startTime = System.currentTimeMillis()
    val ans = if (mode == 1) {
        firstPart(lines)
    } else {
        secondPart(lines)
    }
    val endTime = System.currentTimeMillis()
    println("Execution time: ${endTime - startTime} ms")
    println("ans: $ans")
}

fun firstPart(lines: List<String>): Int {
    return lines.indices.sumOf { row ->
        countSquaresWithTopEdgeIn(row, lines)
    }
}

internal fun countSquaresWithTopEdgeIn(
    row: Int,
    lines: List<String>
): Int {
    val trees = treeColumns(lines[row])
    var totalOfSquares = 0
    for (i in 0..<trees.size - 1) {
        for (j in i + 1..<trees.size) {
            val left = trees[i]
            val right = trees[j]
            val distance = right - left
            if (distance + row >= lines.size) continue
            if (lines[row + distance][left] == '#' && lines[row + distance][right] == '#') {
                totalOfSquares++
            }
        }
    }
    // each square is found from exactly two of its edges
    return totalOfSquares
}

internal fun treeColumns(line: String) = line.indices.filter { line[it] == '#' }
internal fun treePositions(lines: List<String>): List<Pair<Int, Int>> {
    var row = 0
    val positions = mutableListOf<Pair<Int, Int>>()
    lines.forEach { line ->
        val columns = treeColumns(line)
        for (column in columns) {
            positions.add(Pair(row, column))
        }
        row++
    }
    return positions
}

internal fun distance(current: Pair<Int, Int>, next: Pair<Int, Int>) = Pair(
    next.first - current.first,
    next.second - current.second
)

fun secondPart(lines: List<String>): Int {
    var totalSquares = 0
    val trees = treePositions(lines)
    for (i in 0..<trees.size - 1) {
        for (j in i + 1..<trees.size) {
            val left = trees[i]
            val right = trees[j]
            val (dr, dc) = distance(left, right)
            val thirdPointRow = right.first + dc
            val thirdPointColumn = right.second - dr
            if (!isRowValid(thirdPointRow, lines) || !isColumnValid(thirdPointColumn, lines)) {
                continue
            }
            val thirdCorner = lines[thirdPointRow][thirdPointColumn]
            if (thirdCorner == '#') {
                val fourthPointRow = thirdPointRow - dr
                val fourthPointColumn = thirdPointColumn - dc
                if (!isRowValid(fourthPointRow, lines) || !isColumnValid(fourthPointColumn, lines)) {
                    continue
                }
                val fourthCorner = lines[fourthPointRow][fourthPointColumn]
                if (fourthCorner == '#') {
                    totalSquares++
                }
            }
        }
    }
    return totalSquares / 2
}

private fun isColumnValid(thirdPointColumn: Int, lines: List<String>): Boolean =
    (thirdPointColumn >= 0 && thirdPointColumn < lines[0].length)

private fun isRowValid(thirdPointRow: Int, lines: List<String>): Boolean =
    (thirdPointRow >= 0 && thirdPointRow < lines.size)
