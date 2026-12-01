package com.dennie170.challenges.year2026

import com.dennie170.Day

class Day1 : Day<Int>(2026, 1) {

    val numbers: List<Int> = readInput().lines().map { it.toInt() }

    override fun part1(): Int {
        return numbers.groupBy { it }.toList().sortedByDescending { it.second.size }.take(3).fold(1) { acc, pair -> acc * pair.first}
    }

    override fun part2(): Int {
        return numbers.groupBy { it }.toList().sortedBy { it.second.size }.take(3).fold(1) { acc, pair -> acc * pair.first}
    }
}
