package be.vreijsenj.aoc.days

import spock.lang.Specification

class Day02Test extends Specification {

    def "returns total distance robot traveled with program 'obbvb'"() {
        given: "the example puzzle input"
        def input = "obbvb"

        when: "the total distance is calculated"
        def result = new Day02().runPartOne(input)

        then: "the result matches the example answer"
        result == 16
    }

    def "returns total distance robot traveled with program 'roygbv'"() {
        given: "the example puzzle input"
        def input = "roygbv"

        when: "the total distance is calculated"
        def result = new Day02().runPartOne(input)

        then: "the result matches the example answer"
        result == 11
    }

    def "returns total distance robot traveled with program 'vbgyor'"() {
        given: "the example puzzle input"
        def input = "vbgyor"

        when: "the total distance is calculated"
        def result = new Day02().runPartOne(input)

        then: "the result matches the example answer"
        result == 30
    }

    def "returns total distance robot traveled with program 'vvvvvv'"() {
        given: "the example puzzle input"
        def input = "vvvvvv"

        when: "the total distance is calculated"
        def result = new Day02().runPartOne(input)

        then: "the result matches the example answer"
        result == 35
    }

    def "returns the biggest distance the robot could travel with program 'rybryb'"() {
        given: "the example puzzle input"
        def input = "rybryb"

        when: "the total distance is calculated"
        def result = new Day02().runPartTwo(input)

        then: "the result matches the example answer"
        result == 32
    }

    def "returns the biggest distance the robot could travel with program 'groovyyoyo'"() {
        given: "the example puzzle input"
        def input = "groovyyoyo"

        when: "the total distance is calculated"
        def result = new Day02().runPartTwo(input)

        then: "the result matches the example answer"
        result == 55
    }

    def "returns the biggest distance the robot could travel with program 'roygbvroygbvroygbv'"() {
        given: "the example puzzle input"
        def input = "roygbvroygbvroygbv"

        when: "the total distance is calculated"
        def result = new Day02().runPartTwo(input)

        then: "the result matches the example answer"
        result == 103
    }
}