package day04

import com.example.day04.firstPart
import com.example.day04.secondPart
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import java.io.File

class MainTestDay04 {
    private val inputEasyFile = File("src/main/kotlin/day04/inputEasy.txt")
    private val inputEasyFile2 = File("src/main/kotlin/day04/inputEasy2.txt")
    private val inputEasyFilePart2 = File("src/main/kotlin/day04/inputEasyPart2.txt")
    private val inputFile = File("src/main/kotlin/day04/input.txt")

    private val inputEasyLines = inputEasyFile.readLines().toMutableList()
    private val inputEasyLines2 = inputEasyFile2.readLines().toMutableList()
    private val inputEasyLinesPart2 = inputEasyFilePart2.readLines().toMutableList()
    private val inputLines = inputFile.readLines().toMutableList()


    @Test
    fun `We get the correct result for the easy input`(){
        //given
        //when
        val result = firstPart(inputEasyLines)
        //Then
        val expectedResult = 5
        assertEquals(expectedResult, result)
    }
    @Test
    fun `We get the correct result for the easy input 2`(){
        //given
        //when
        val result = firstPart(inputEasyLines2)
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
        val expectedResult = 8019
        assertEquals(expectedResult, result)
    }

    @Test
    fun `We get the correct result for the easy input part 2`(){
        //given
        //when
        val result = secondPart(inputEasyLinesPart2)
        //Then
        val expectedResult = 16
        assertEquals(expectedResult, result)
    }

    @Test
    fun `We get the correct result for the real input part 2`(){
        //given
        //when
        val result = secondPart(inputLines)
        //Then
        val expectedResult = 1561
        assertEquals(expectedResult, result)
    }
}