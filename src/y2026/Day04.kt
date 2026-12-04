package y2026

import Day

object Day04 : Day(year = 2026, isTest = false) {

    override fun part1(): Any =
        lines.sumOf(::minInstructionLength)

    private fun minInstructionLength(barcode: String): Long {
        barcode.indices.forEach { index ->
            val instructionLength = index + 1
            val chunks = barcode.chunked(instructionLength)
            val parts = (0 until instructionLength).map { i -> chunks.mapTo(mutableSetOf()) { it.getOrElse(i) { '?' } } }
            val works = parts.all { it.size == 1 || (it.size == 2 && it.contains('?')) }
            if (works) return instructionLength.toLong()
        }
        throw IllegalStateException(barcode)
    }

    override fun part2(): Any =
        minInstructionLength(lines.joinToString(""))

}