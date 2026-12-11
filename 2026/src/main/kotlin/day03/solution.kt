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
        countSquaresWithTopEdgeIn( row, lines)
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
    return totalOfSquares
}

internal fun treeColumns(line: String) = line.indices.filter { line[it] == '#' }

fun secondPart(lines: List<String>): Int {
    
    return 0
}
