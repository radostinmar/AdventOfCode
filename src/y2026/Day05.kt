package y2026

import Day

object Day05 : Day(year = 2026, isTest = false) {

    private val buttons = "\\[([\\d+*\\->/a-z]+)]".toRegex()
        .findAll(text)
        .map { it.groupValues[1] }
        .map { button ->
            when {
                button.all { it.isDigit() } -> Button.Append(button.toInt())
                button.startsWith("*") -> Button.Multiply(button.takeLast(1).toInt())
                button.startsWith("/") -> Button.Divide(button.takeLast(1).toInt())
                button.contains("->") -> Button.Replace(button.take(1), button.takeLast(1))
                button == "oct" -> Button.Octal
                button == "bksp" -> Button.Backspace
                else -> throw IllegalStateException("Button string not valid")
            }
        }


    private val tested = mutableSetOf<Input>()

    private val results = mutableSetOf<Int>()
    private val resultsPt2 = mutableSetOf<Int>()
    private val lastBtn = mutableMapOf<Int, Button?>()

    override fun part1(): Any {
        calculateOptions(Input(0, 3))
        return results.sum()
    }

    override fun part2(): Any {
        calculateOptionsPt2(0, null)
        println(lastBtn.toList().joinToString("\n"))
        return resultsPt2.sum()
    }

    private fun calculateOptions(input: Input) {
        if (input.remaining == 0) {
            results.add(input.value)
            return
        }
        if (input in tested) return
        buttons.forEach { button ->
            calculateOptions(Input(button.perform(input.value), input.remaining - 1))
        }
    }

    private fun calculateOptionsPt2(value: Int, lastBtn: Button?) {
        if (value in resultsPt2) return
        this.lastBtn[value] = lastBtn
        resultsPt2.add(value)
        buttons.forEach { button ->
            val result = button.perform(value)
            if(result > 9999) return@forEach
            calculateOptionsPt2(result, lastBtn = button)
        }
    }

    private sealed interface Button {
        fun perform(value: Int): Int

        data class Append(val value: Int) : Button {
            override fun perform(value: Int): Int = if (value == 0) this.value else "$value${this.value}".toInt()
        }

        data class Multiply(val value: Int) : Button {
            override fun perform(value: Int): Int = value * this.value
        }

        data class Divide(val value: Int) : Button {
            override fun perform(value: Int): Int = value / this.value
        }

        data class Replace(val from: String, val to: String) : Button {
            override fun perform(value: Int): Int = value.toString().replace(from, to).toInt()
        }

        data object Octal : Button {
            override fun perform(value: Int): Int = value.toString(8).toInt()
        }

        data object Backspace : Button {
            override fun perform(value: Int): Int = value.toString().dropLast(1).ifEmpty { "0" }.toInt()
        }
    }

    private data class Input(val value: Int, val remaining: Int)
}