package com.dennie170.challenges.year2025

import com.dennie170.Day
import kotlin.math.pow
import kotlin.math.sqrt

class Day8 : Day<Int>(2025, 8) {

    val input: String = readInput().trim()

    data class Position(val x: Int, val y: Int, val z: Int)

    override fun part1(): Int {
        val junctionBoxes = input.lines()
            .map { line ->
                line.split(',')
                    .map { str -> str.toInt() }
                    .let { (x, y, z) -> Position(x, y, z) }
            }

        // Start each item as a separate circuit
        val circuits = listOf<HashSet<Position>>(*(junctionBoxes.map { hashSetOf(it) }).toTypedArray())

        for (box in junctionBoxes) {
            val circuit = circuits.find { it.contains(box) }!!

            val closest = junctionBoxes.filter { it != box }.minBy { getDistance(box, it) }

            val closestCircuit = circuits.find { it.contains(closest) }!!

            circuit.add(closest)
            closestCircuit.remove(closest)
        }

        return circuits.sortedByDescending {it.size }
            .take(3)
            .let { (a, b, c) ->
                a.size * b.size * c.size
            } * 1000

    }

    private fun getDistance(a: Position, b: Position): Double {
        return sqrt(
            (a.x.toDouble() - b.x.toDouble()).pow(2) +
                    (a.y.toDouble() - b.y.toDouble()).pow(2) +
                    (a.z.toDouble() - b.z.toDouble()).pow(2)
        )
    }


    override fun part2(): Int {
        TODO()
    }
}
