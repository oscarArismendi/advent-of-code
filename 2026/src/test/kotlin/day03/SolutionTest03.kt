package day03

import com.example.day03.countSquaresWithTopEdgeIn
import com.example.day03.treeColumns
import com.example.day03.firstPart
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments
import org.junit.jupiter.params.provider.MethodSource
import java.io.File

class SolutionTest03 {
    private val inputEasyFile = File("src/main/kotlin/day03/inputEasy.txt")
    private val inputEasyFile2 = File("src/main/kotlin/day03/inputEasy2.txt")
    private val inputFile = File("src/main/kotlin/day03/input.txt")

    private val inputEasyLines = inputEasyFile.readLines().toMutableList()
    private val inputEasyLines2 = inputEasyFile2.readLines().toMutableList()
    private val inputLines = inputFile.readLines().toMutableList()

    @Test
    fun `We get the correct result for the easy input`(){
        //given
        //when
        val result = firstPart(inputEasyLines)
        //Then
        val expectedResult = 1
        assertEquals(expectedResult, result)
    }
    
    @Test
    fun `We get the correct result for the easy input 2`(){
        //given
        //when
        val result = firstPart(inputEasyLines2)
        //Then
        val expectedResult = 30
        assertEquals(expectedResult, result)
    }
    
    @Test
    fun `We get the correct result for the real input`(){
        //given
        //when
        val result = firstPart(inputLines)
        //Then
        val expectedResult = 398
        assertEquals(expectedResult, result)
    }

    @ParameterizedTest(name = "{0} -> {1}")
    @MethodSource("smallGrids")
    fun `We count the squares on small grids`(grid: List<String>, expected: Int) {
        assertEquals(expected, firstPart(grid))
    }

    @Test
    fun `findTreePositions returns the column of every tree in the line`() {
        assertEquals(listOf(0, 3, 5), treeColumns("#..#.#"))
    }

    @Test
    fun `countSquares counts the squares whose top edge is on the given row`() {
        val lines = listOf("###", "###", "###")
        assertEquals(3, countSquaresWithTopEdgeIn( 0, lines))
    }

    companion object {
        @JvmStatic
        fun smallGrids() = listOf(
            Arguments.of(listOf("##", "##"), 1),
            Arguments.of(listOf("###", "###", "###"), 5),
            Arguments.of(listOf("#..#", "#..#"), 0),
            Arguments.of(listOf("##", "#."), 0),
            Arguments.of(listOf("#.#", "..."), 0),
        )
    }
}
