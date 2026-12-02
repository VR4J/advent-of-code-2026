package be.vreijsenj.aoc.days

import be.vreijsenj.aoc.utils.PuzzleUtils
import be.vreijsenj.aoc.utils.multiply
import kotlin.time.measureTime

object Day02 {

    val WAYPOINT_PATTERNS = mapOf(
        "r" to listOf("r", "o", "y", "g", "b", "v"),
        "o" to listOf("o", "y", "g", "b", "v", "r"),
        "y" to listOf("y", "g", "b", "v", "r", "o"),
        "g" to listOf("g", "b", "v", "r", "o", "y"),
        "b" to listOf("b", "v", "r", "o", "y", "g"),
        "v" to listOf("v", "r", "o", "y", "g", "b")
    )

    class Waypoint(val color: String)

    @JvmStatic
    fun main(args: Array<String>) {
        val elapsed = measureTime {
            val input = PuzzleUtils.getInputAsText(2, 1)

            val resultPartOne = runPartOne(input);
            val resultPartTwo = runPartTwo(input);

            println("Result (pt.1): $resultPartOne")
            println("Result (pt.2): $resultPartTwo")
        }

        println("Took $elapsed")
    }

    fun runPartOne(input: String): Int {
        val program = parse(input)

        return traverse(program);
    }

    fun runPartTwo(input: String): Int {
        val program = rearrange(
            parse(input)
        )

        return traverse(program);
    }

    fun parse(input: String): List<Waypoint> {
        return input.split("")
            .filter { it.isNotEmpty() }
            .map { Waypoint(it) }
    }

    fun traverse(program: List<Waypoint>): Int {
        var start = Waypoint("r");

        return program.sumOf {
            val distance = travel(start, it)

            start = it;

            distance
        }
    }

    fun travel(from: Waypoint, to: Waypoint): Int {
        if(from.color == to.color) return 6;

        val pattern = WAYPOINT_PATTERNS[from.color]!!

        return pattern.indexOf(to.color) - pattern.indexOf(from.color)
    }

    fun rearrange(program: List<Waypoint>): List<Waypoint> {
        // We know this because we always start on "R".
        val farthest = listOf("r", "v", "b", "g", "y", "o");

        return farthest
            .flatMap { program.filter { waypoint -> it == waypoint.color } }
            .toList();
    }
}