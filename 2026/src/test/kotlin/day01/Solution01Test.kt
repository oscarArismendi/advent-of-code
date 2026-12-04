package day01

import com.example.day01.firstPart
import com.example.day01.getTheThreeLeastConcurrent
import com.example.day01.getTheThreeMostConcurrent
import com.example.day01.secondPart
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import java.io.File

class Solution01Test {
    private val inputEasyFile = File("src/main/kotlin/day01/inputEasy.txt")
    private val inputFile = File("src/main/kotlin/day01/input.txt")
    
    private val inputEasyLines = inputEasyFile.readLines().toMutableList()
    private val inputLines = inputFile.readLines().toMutableList()

    val threeMostRepeatedEasyInput = listOf("57", "43", "76")
    val threeLeastRepeatedEasyInput = listOf("55", "45", "78")

    @Test
    fun `We get the three most repeated values the part 1 easy input`(){
        //given
        //when
        val result = getTheThreeMostConcurrent(inputEasyLines)
        //Then
        val expectedResult = threeMostRepeatedEasyInput
        assertEquals(expectedResult, result)
    }
    
    @Test
    fun `We get the three least repeated values the part 2 easy input`(){
        //given
        //when
        val result = getTheThreeLeastConcurrent(inputEasyLines)
        //Then
        val expectedResult = threeLeastRepeatedEasyInput
        assertEquals(expectedResult, result)
    }
    
    @Test
    fun `We get the correct answer for the part 1 easy input`(){
        //given
        //when
        val result = firstPart(threeMostRepeatedEasyInput)
        //Then
        val expectedResult = 186276
        assertEquals(expectedResult, result)
    }        
    
    @Test
    fun `We get the correct answer for the part 2 easy input`(){
        //given
        //when
        val result = secondPart(threeLeastRepeatedEasyInput)
        //Then
        val expectedResult = 193050
        assertEquals(expectedResult, result)
    }    
    
    @Test
    fun `We get the correct answer for the part 1 real input`(){
        //given
        //when
        val threeMostConcurrent = getTheThreeMostConcurrent(inputLines)
        val result = firstPart(threeMostConcurrent)
        //Then
        val expectedResult = 392977760
        // assertTrue(expectedResult > result)
        assertEquals(expectedResult, result)
    }    
    
    @Test
    fun `We get the correct answer for the part 2 real input`(){
        //given
        //when
        val threeLeastConcurrent = getTheThreeLeastConcurrent(inputLines)
        val result = secondPart(threeLeastConcurrent)
        //Then
        val expectedResult = 93999312
        //assertTrue(expectedResult > result)
        assertEquals(expectedResult, result)
    }
    
    
    
}