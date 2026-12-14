package day03

import com.example.day03.countSquaresWithTopEdgeIn
import com.example.day03.distance
import com.example.day03.treeColumns
import com.example.day03.firstPart
import com.example.day03.secondPart
import com.example.day03.treePositions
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
    
    @Test
    fun `return all the position of the squares`() {
        val lines = listOf("#..#", "#..#")
        val expected = listOf(
            0 to 0,
            0 to 3,
            1 to 0,
            1 to 3,
        )
        assertEquals(expected, treePositions( lines))
    }
    
    @Test
    fun `return the distance between two trees`() {
        /*
        .#...
        ....#
         */
        val firstPoint = Pair(0, 1)
        val secondPoint = Pair(1, 4)
        val expected = Pair(1,3)
        assertEquals(expected, distance( firstPoint,secondPoint))
    }

    @ParameterizedTest(name = "{0} -> 1")
    @MethodSource("singleRotatedSquares")
    fun `part 2 counts a single square at any rotation once`(grid: List<String>) {
        assertEquals(1, secondPart(grid))
    }

    @ParameterizedTest(name = "{1} squares")
    @MethodSource("multiSquareGrids")
    fun `part 2 counts every square on maps with several`(grid: List<String>, expected: Int) {
        assertEquals(expected, secondPart(grid))
    }


    @Test
    fun `We get the correct result for the real input in the second part`(){
        //given
        //when
        val result = secondPart(inputLines)
        //Then
        val expectedResult = 2076
        assertEquals(expectedResult, result)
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

        @JvmStatic
        fun multiSquareGrids() = listOf(
            Arguments.of(
                listOf(
                    "#..#..#",
                    ".......",
                    ".......",
                    "#..#..#",
                    ".......",
                    ".......",
                    "#..#..#",
                ), 6
            ),
            Arguments.of(
                listOf(
                    "..#....",
                    "....#..",
                    ".#....#",
                    "...#...",
                    "#....#.",
                    "..#....",
                    "....#..",
                ), 6
            ),
            Arguments.of(
                listOf(
                    "#.###",
                    ".##.#",
                    "##.##",
                    ".#.#.",
                    ".##.#",
                ), 5
            ),
            Arguments.of(List(7) { "#######" }, 196),
        )

        @JvmStatic
        fun singleRotatedSquares() = listOf(
            listOf(
                "#...#",
                ".....",
                ".....",
                ".....",
                "#...#",
            ),
            listOf(
                ".#...",
                "....#",
                ".....",
                "#....",
                "...#.",
            ),
            listOf(
                "..#..",
                ".....",
                "#...#",
                ".....",
                "..#..",
            ),
            listOf(
                "....#..",
                ".......",
                "#......",
                ".......",
                "......#",
                ".......",
                "..#....",
            ),
        )
    }
}
