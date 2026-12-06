package y2026

import Day
import util.Edge
import util.Point
import util.dijkstra
import kotlin.math.abs

object Day06 : Day(year = 2026, isTest = false) {

    override fun part1(): Any {
        val connections = mutableSetOf<Pair<Int, Int>>()
        lines.forEach { line ->
            val elements = line.split("[-,]".toRegex()).map { it.toInt() }
            val start = elements.first()
            val ends = elements.drop(1)
            ends.forEach { end -> connections.add(start to end) }
        }
        val occurrences = mutableMapOf<Int, Int>()
        connections.forEach { [start, end] ->
            occurrences.compute(start) { _, old -> (old ?: 0) + 1 }
            occurrences.compute(end) { _, old -> (old ?: 0) + 1 }
        }
        var endNodes = occurrences
            .mapTo(mutableListOf()) { [start, end] -> start to end }
            .filter { it.second < 4 }
            .mapTo(mutableSetOf()) { it.first }

        while (endNodes.size > 1) {
            val newEndNodes = mutableSetOf<Int>()
            connections.retainAll { [start, end] ->
                when {
                    start in endNodes && end in endNodes -> false
                    start in endNodes -> {
                        newEndNodes.add(end)
                        false
                    }

                    end in endNodes -> {
                        newEndNodes.add(start)
                        false
                    }

                    else -> true
                }
            }
            endNodes = newEndNodes
        }
        return endNodes.first()
    }

    override fun part2(): Any {
        val edges = mutableSetOf<Edge>()
        lines.forEach { line ->
            val elements = line.split("[-,]".toRegex()).map { it.toInt() }
            val start = elements.first()
            val ends = elements.drop(1)
            ends.forEach { end ->
                edges.add(Edge(start = Point(start, 0), end = Point(end, 0)))
                edges.add(Edge(start = Point(end, 0), end = Point(start, 0)))
            }
        }

        val equations = listOf(
            Triple(47, 30, dijkstra(Point(1, 0), Point(2026, 0), edges).distance),
            Triple(29, 59, dijkstra(Point(2, 0), Point(2026, 0), edges).distance),
            Triple(56, 35, dijkstra(Point(3, 0), Point(2026, 0), edges).distance),
        ).also { println(it) }

        val range = -100..100
        return range.flatMap { x ->
            range.filter { y ->
                equations.all { [a, b, c] ->
                    abs(x - a) + abs(y - b) == c
                }
            }.map { y -> Point(x, y) }
        }
    }
}
