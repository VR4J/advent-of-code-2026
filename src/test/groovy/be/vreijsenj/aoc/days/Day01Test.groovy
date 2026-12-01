package be.vreijsenj.aoc.days

import spock.lang.Specification

class Day01Test extends Specification {

    def "returns sum of most common container ids"() {
        given: "the example puzzle input"
        def input = [
                "57",
                "57",
                "55",
                "57",
                "76",
                "78",
                "57",
                "45",
                "43",
                "78",
                "43",
                "76",
                "43",
                "78",
                "57",
                "45",
                "57",
                "76",
                "43",
                "43",
                "76"
        ]

        when: "the total number is calculated"
        def result = new Day01().runPartOne(input)

        then: "the result matches the example answer"
        result == 186276
    }

    def "returns sum of least common container ids"() {
        given: "the example puzzle input"
        def input = [
                "57",
                "57",
                "55",
                "57",
                "76",
                "78",
                "57",
                "45",
                "43",
                "78",
                "43",
                "76",
                "43",
                "78",
                "57",
                "45",
                "57",
                "76",
                "43",
                "43",
                "76"
        ]

        when: "the total clicks is calculated"
        def result = new Day01().runPartTwo(input)

        then: "the result matches the example answer"
        result == 193050
    }
}