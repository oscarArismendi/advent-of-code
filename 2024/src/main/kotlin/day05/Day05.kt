package day05

import java.io.File


fun mapOfPageOrder(lines: List<String>): MutableMap<String,MutableList<String>>{

    val pageOrder = mutableMapOf<String,MutableList<String>> ()
    lines.forEach { line ->
        if(line.contains('|')){
            line.split('|').zipWithNext().forEach{(a,b) ->
                // println("a: $a  - b: $b")
                pageOrder.getOrPut(a) { mutableListOf() } += b
            }
        }
    }
    return pageOrder
}

fun listOfUpdates(lines: List<String>): MutableList<List<String>>{
    val updateList = mutableListOf<List<String>>()
    lines.forEach { line ->
        if(line.contains(',')){
            updateList.add(line.split(','))
        }
    }
    return updateList
}

fun firstPart(lines: List<String>) {
    val pageOrder = mapOfPageOrder(lines)
    val updateList = listOfUpdates(lines)
    var ans = 0;
    /* for(key in pageOrder.keys){
        println(key)
        println(pageOrder[key])
    }
    println("---------update list------------")*/
    var lastPageNumbersList = mutableListOf<String>()
    var isCorrect = true
    for(update in updateList){
        for(pageNumber in update){
            // print(pageOrder[pageNumber])
            // print(" - $pageNumber")
            lastPageNumbersList.forEach { pgNumb ->
                if(pageOrder[pageNumber] != null ){
                    if(pageOrder[pageNumber]!!.contains(pgNumb)){
                        isCorrect = false
                    }

                }

            }
            // print(", ")
            lastPageNumbersList.add(pageNumber)
        }
        val updateSize = lastPageNumbersList.size
        if(isCorrect){
            if(updateSize == 1){
                println(lastPageNumbersList.last())
                ans += lastPageNumbersList.last().toInt()
            }else{
                ans += lastPageNumbersList[updateSize/2].toInt()
                println(lastPageNumbersList[updateSize/2])
            }
        }else{
            // println("Is Not Correct")
            isCorrect = true;
        }
        lastPageNumbersList = mutableListOf<String>()
    }
    println(ans)
}

fun secondPart(lines: List<String>) {
    val pageOrder = mapOfPageOrder(lines)
    val updateList = listOfUpdates(lines)
    var ans = 0;
     for(key in pageOrder.keys){
        println(key)
        println(pageOrder[key])
    }
    var lastPageNumbersList = mutableListOf<String>()
    var isCorrect = true
    for(update in updateList){
        for(pageNumber in update){
            // print(pageOrder[pageNumber])
            // print(" - $pageNumber")
            lastPageNumbersList.forEach { pgNumb ->
                if(pageOrder[pageNumber] != null ){
                    if(pageOrder[pageNumber]!!.contains(pgNumb)){
                        isCorrect = false
                    }

                }

            }
            // print(", ")
            lastPageNumbersList.add(pageNumber)
        }
        val updateSize = lastPageNumbersList.size
        if(!isCorrect){
            if(updateSize == 1){
                println(lastPageNumbersList.last())
                ans += lastPageNumbersList.last().toInt()
            }else{
                ans += lastPageNumbersList[updateSize/2].toInt()
                println(lastPageNumbersList[updateSize/2])
            }
            isCorrect = true
        }
        lastPageNumbersList = mutableListOf<String>()
    }
    println(ans)
}

fun main(){
val filename = "src/main/kotlin/day05/input.txt"
val lines = File(filename).readLines()
val mode = readln().trim().toInt()
if(mode == 1){
    firstPart(lines)
}else{
    secondPart(lines)
}
}