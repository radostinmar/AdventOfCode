package y2026

import Day

object Day03 : Day(year = 2026, isTest = false) {

    override fun part1(): Any {
        var count = 0

        lines.forEachIndexed { y, line ->
            val potentialStarts = mutableListOf<Int>()
            line.forEachIndexed { x, char ->
                if (char == '#') {
                    potentialStarts.forEach { startX ->
                        val length = x - startX
                        if (isTree(startX, y + length) && isTree(x, y + length)) count++
                    }
                    potentialStarts.add(x)
                }
            }
        }

        return count
    }

    override fun part2(): Any {
        var count = 0
        val potentialStarts = mutableListOf<Pair<Int, Int>>()

        lines.forEachIndexed { y, line ->
            line.forEachIndexed { x, char ->
                if (char == '#') {
                    potentialStarts
                        .filter { (startX, startY) -> startY < y && x <= startX }
                        .forEach { (startX, startY) ->
                            val yDiff = y - startY
                            val xDiff = startX - x
                            if (isTree(startX + yDiff, startY + xDiff) && isTree(x + yDiff, y + xDiff)) count++
                        }
                    potentialStarts.add(x to y)
                }
            }
        }

        return count
    }

    private fun isTree(x: Int, y: Int): Boolean = lines.getOrNull(y)?.getOrNull(x) == '#'
}