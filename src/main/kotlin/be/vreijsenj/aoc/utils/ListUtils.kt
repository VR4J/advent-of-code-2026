package be.vreijsenj.aoc.utils

fun List<Int>.multiply(): Int {
    return reduce { left, right -> left * right }
}