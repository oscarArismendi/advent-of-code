package com.example.day02

import java.io.File

fun main() {
    val fileName = "src/main/kotlin/day01/inputEasy.txt"
    val lines = File(fileName).readLines().toMutableList()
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

val BASE_STRING = "roygbv"

//val positions = mapOf(
//    "r" to 0,
//    "o" to 1,
//    "y" to 2,
//    "g" to 3,
//    "b" to 4,
//    "v" to 5
//)
// option + cmd + l 
fun firstPart(lines: List<String>): Int {
    var ans = 0
    val request = lines[0]
    var currentPosition = 0
    request.forEach { value ->
        // val targetPosition : Int = positions[value.toString()]
        val targetPosition = BASE_STRING.indexOf(value)
        val distance = calculateDistance(currentPosition, targetPosition)
        ans += distance
        currentPosition = targetPosition
    }
    return ans
}
// fold and reduce

//val numbers: List<Int> = listOf(1, 2, 3)
//val sum: Int = numbers.reduce { acc, next -> acc + next }

fun secondPart(lines: List<String>): Int {
    var ans = 0
    val request = lines[0]
    val countOfEach = countOfLetters(request)
    var currentPosition = 0
    var targetPosition = 0
    do {
        if(countOfEach[targetPosition] == 0){
            targetPosition--
            if(targetPosition < 0){ targetPosition = 5}
            continue
        }
        if(targetPosition == 0){
            ans += countOfEach[targetPosition]*6
        }else{
            ans += calculateDistance(currentPosition, targetPosition)
            ans += (countOfEach[targetPosition]-1)*6
            currentPosition = targetPosition
        }
        

        targetPosition--
        if(targetPosition < 0){ targetPosition = 5}
    }while(targetPosition != 0)
    
    return ans
}

fun countOfLetters(request: String): List<Int> {
    return listOf(
        request.count { it == 'r' },
        request.count { it == 'o' },
        request.count { it == 'y' },
        request.count { it == 'g' },
        request.count { it == 'b' },
        request.count { it == 'v' },
    )
}

fun calculateDistance(currentPosition: Int, targetPosition: Int): Int {
    var result = targetPosition - currentPosition
    if (result <= 0) {
        result += 6
    }
    return result
}

//HW; intellij shortcuts

fun part1(fileName: String): Long {

    val input = File(fileName).readLines().first()

    var currentWayPoint = 'r'
    val listOfWayPoints = listOf('r', 'o', 'y', 'g', 'b', 'v') // 
    var counter = 0L
    input.forEach { nextWayPoint ->
        val index = listOfWayPoints.indexOf(nextWayPoint) - listOfWayPoints.indexOf(currentWayPoint) // r -> o => 1 - 0 = 1
        counter += (if (index <= 0) index + listOfWayPoints.size else index)
        currentWayPoint = nextWayPoint
    }

    return counter
}
