package y2026

import Day
import util.product
import util.toInts

object Day01 : Day(year = 2026, isTest = false) {
    override fun part1(): Any {
        val timesInList = mutableMapOf<Int, Int>()
        lines.toInts().forEach {
            timesInList[it] = timesInList.getOrDefault(it, 0) + 1
        }
        return timesInList.toList()
            .sortedByDescending { it.second }
            .take(3)
            .map { it.first }
            .product()
    }

    override fun part2(): Any {
        val timesInList = mutableMapOf<Int, Int>()
        lines.toInts().forEach {
            timesInList[it] = timesInList.getOrDefault(it, 0) + 1
        }
        return timesInList.toList()
            .sortedBy { it.second }
            .take(3)
            .map { it.first }
            .product()
    }
}