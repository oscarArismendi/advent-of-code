package com.example.day01

import java.io.File
import java.util.SortedMap

fun main() {
    val fileName = "src/main/kotlin/day01/inputEasy.txt"
    val lines = File(fileName).readLines().toMutableList()
    val mode = readln().trim().toInt() // Read user input to determine which part to run
    val startTime = System.currentTimeMillis()
    val ans = if(mode == 1){
        val threeMostRepeated = getTheThreeMostConcurrent(lines)
        firstPart(threeMostRepeated)
    }else{
        secondPart(lines)
    }
    val endTime = System.currentTimeMillis()
    println("Execution time: ${endTime - startTime} ms")
    println("ans: $ans")
}

fun firstPart(threeMostRepeated: List<String>): Int {
    val ans = threeMostRepeated[0].toInt() * threeMostRepeated[1].toInt() * threeMostRepeated[2].toInt()
    return ans
}

fun getTheThreeMostConcurrent(lines: MutableList<String>): List<String> {
    val sortedCounter = countOccurrences(lines)
    val result = sortedCounter.keys.toList().reversed().slice(0..2)
    return result
}

fun getTheThreeLeastConcurrent(lines: MutableList<String>): List<String> {
    val sortedCounter = countOccurrences(lines)
    val result = sortedCounter.keys.toList().slice(0..2)
    return result
}

fun secondPart(threeLeastRepeated: List<String>): Int {
    val ans = threeLeastRepeated[0].toInt() * threeLeastRepeated[1].toInt() * threeLeastRepeated[2].toInt()
    return ans
}

private fun countOccurrences(lines: MutableList<String>): SortedMap<String, Int> {
    val counter = mutableMapOf<String, Int>()
    lines.forEach {
        counter[it] = counter.getOrDefault(it, 0) + 1
    }
    val sortedCounter = counter.toSortedMap(compareBy<String> { counter[it] }.thenBy { it })
    return sortedCounter
}
