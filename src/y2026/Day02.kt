package y2026

import Day

object Day02 : Day(year = 2026, isTest = false) {
    private const val ORDER = "roygbv"

    override fun part1(): Any = calculateDistance(text)

    override fun part2(): Any {
        val occurrences = text
            .groupBy { it }
            .mapValues { it.value.size }
            .toMutableMap()
        var current = 'r'
        var newInstructions = ""
        val sortedMap = ORDER.associateWith(::sortedByDistanceDescending)
        while (occurrences.isNotEmpty()) {
            val next = sortedMap[current]!!.first { it in occurrences }
            newInstructions += next.toString().repeat(occurrences[next]!!)
            occurrences.remove(next)
            current = next
        }
        return calculateDistance(newInstructions)
    }

    private fun calculateDistance(instructions: String): Int {
        var result = 0
        var current = 'r'
        instructions.forEach { instruction ->
            val currentIndex = ORDER.indexOf(current)
            val instructionIndex = ORDER.indexOf(instruction)
            val distance = (instructionIndex - currentIndex) % ORDER.length
            result += if (distance > 0) distance else distance + ORDER.length
            current = instruction
        }
        return result
    }

    private fun sortedByDistanceDescending(current: Char): String {
        val index = ORDER.indexOf(current)
        val first = ORDER.substring(0, index + 1)
        val second = if (index < ORDER.lastIndex) ORDER.substring(index + 1) else ""
        return (second + first).reversed()
    }
}