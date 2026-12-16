package com.example.day04

import java.io.File

fun main() {
    val fileName = "src/main/kotlin/day04/inputEasy.txt"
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
    var ans = 0
    lines.forEach { line ->
        //o??v???y
        //ovy
        var estimate = maxOf(line.filter { it != '?' }.toSet().size, 1)

        // 3
        // if( line[0] === line[3] //until length of string
        // 4 % 3 =1 
        // 0 3 6  // index % distinctChar = 0
        // 1 4  7 // 4 % 3 =1
        // 2 5  8 // 5 % 3 = 2
        //o??v???y
        // for begin distic... size
        for (i in estimate..line.length) {
            if (isEstimateValid(i, line)) {
                estimate = i
                break
            }
        }
        ans += estimate

    }
    return ans
}

private fun isEstimateValid(estimate: Int, line: String): Boolean {
    for (i in 0..<estimate) {
        var holder = ""
        // i = 0  +3 +3 +3 < line.size
        for (j in i..<line.length step estimate) {
            if (line[j] == '?') continue
            if (holder.isNotEmpty() && holder[0] != line[j]) return false
            if (holder.isEmpty()) holder = line[j].toString()
        }
    }
    return true
}

//    fun part1(fileName: String): Long {
//        var counter = 0L
//        val input = File(fileName).readLines()
//
//        input.forEach { barcode ->
//            var estimate = maxOf(1, barcode.toList().filter { it != '?' }.distinct().size)
//            var found = false
//
//            while (!found) {
//                val slots = Array(estimate) { "" }
//                var clash = false
//
//                for ((index, ch) in barcode.withIndex()) {
//                    if (ch == '?') continue
//                    val slot = index % estimate
//                    if (slots[slot] == "") {
//                        slots[slot] = ch.toString()
//                    } else if (slots[slot] != ch.toString()) {
//                        clash = true
//                        break
//                    }
//                }
//
//                if (clash) estimate++  else found = true
//            }
//
//
//            counter += estimate
//
//        }
//        
//        return counter
//    }

fun secondPart(lines: List<String>): Int {
    var fullLine = ""
    lines.forEach { line ->
        fullLine += line
    }
    return firstPart(listOf(fullLine))
}

