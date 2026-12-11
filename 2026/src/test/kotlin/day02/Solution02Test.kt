package day02

import com.example.day02.firstPart
import com.example.day02.secondPart
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import java.io.File

class Solution02Test {
    private val inputEasyFile = File("src/main/kotlin/day02/inputEasy.txt")
    private val inputEasyFile2 = File("src/main/kotlin/day02/inputEasy2.txt")
    private val inputFile = File("src/main/kotlin/day02/input.txt")

    private val inputEasyLines = inputEasyFile.readLines().toMutableList()
    private val inputEasyLines2 = inputEasyFile2.readLines().toMutableList()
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
    @Test
    fun `We get the correct result for the real input part 2`(){
        //given
        //when
        val result = secondPart(inputLines)
        //Then
        val expectedResult = 5995
        assertEquals(expectedResult, result)
    }
    
    @Test
    fun `We get the correct result for the easy input part 2`(){
        //given
        //when
        val result = secondPart(inputEasyLines2)
        //Then
        val expectedResult = 32
        assertEquals(expectedResult, result)
    }

}