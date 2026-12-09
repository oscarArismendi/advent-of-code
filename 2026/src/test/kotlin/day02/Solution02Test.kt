package day02

import com.example.day02.firstPart
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import java.io.File

class Solution02Test {
    private val inputEasyFile = File("src/main/kotlin/day02/inputEasy.txt")
    private val inputFile = File("src/main/kotlin/day02/input.txt")

    private val inputEasyLines = inputEasyFile.readLines().toMutableList()
    private val inputLines = inputFile.readLines().toMutableList()
    
    @Test
    fun `We get the correct result for the easy input`(){
        //given
        //when
        val result = firstPart(inputEasyLines)
        //Then
        val expectedResult = 16
        assertEquals(expectedResult, result)
    }
    
    @Test
    fun `We get the correct result for the real input`(){
        //given
        //when
        val result = firstPart(inputLines)
        //Then
        val expectedResult = 3686
        assertEquals(expectedResult, result)
    }
}