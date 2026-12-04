package com.dennie170.challenges.year2026

import com.dennie170.Day

class Day2 : Day<Int>(2026, 2) {

    val program: CharArray = readInput().trim().toCharArray()

    val waypointMap = mapOf(
        'r' to 0,
        'o' to 1,
        'y' to 2,
        'g' to 3,
        'b' to 4,
        'v' to 5,
    )


    override fun part1(): Int {
        var currentPosition = 0
        var currentChar = 'r'
        var totalSteps = 0

        for (instruction in program) {
            val steps = if(currentChar == instruction) {
                6
            } else {
                distanceBetween(currentChar, instruction)
            }

            currentChar = instruction
            currentPosition += steps
            totalSteps += steps
        }

        return totalSteps
    }

    private fun distanceBetween(a: Char, b: Char): Int {
        val steps = waypointMap[b]!! - waypointMap[a]!!

        return if(steps < 0) steps + 6 else steps
    }

    override fun part2(): Int {
        return -1
    }
}
