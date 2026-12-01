package be.vreijsenj.aoc.days

import be.vreijsenj.aoc.utils.PuzzleUtils
import be.vreijsenj.aoc.utils.multiply
import kotlin.time.measureTime

object Day01 {

    @JvmStatic
    fun main(args: Array<String>) {
        val elapsed = measureTime {
            val input = PuzzleUtils.getInput(1, 1)

            val resultPartOne = runPartOne(input);
            val resultPartTwo = runPartTwo(input);

            println("Result (pt.1): $resultPartOne")
            println("Result (pt.2): $resultPartTwo")
        }

        println("Took $elapsed")
    }

    fun runPartOne(input: List<String>): Int {
        val sorted = groupByCount(input)
            .sortedByDescending { (value, count) -> count }
            .map { (value, count) -> value }

        return sorted
            .take(3)
            .multiply()
    }

    fun runPartTwo(input: List<String>): Int {
        val sorted = groupByCount(input)
            .sortedBy { (value, count) -> count }
            .map { (value, count) -> value }

        return sorted
            .take(3)
            .multiply()
    }

    fun groupByCount(input: List<String>): List<Pair<Int, Int>> {
        return input
            .map { it.toInt() }
            .groupingBy { it }
            .eachCount()
            .toList()
    }
}