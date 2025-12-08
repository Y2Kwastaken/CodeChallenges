package sh.miles.aoc.year.y2025

import sh.miles.aoc.utils.ResultUnion
import sh.miles.aoc.year.Day
import java.nio.file.Path
import kotlin.io.path.readLines

object Day6 : Day {
    override fun run(file: Path): ResultUnion {
        val format = file.readLines().map {
            val smart = StringBuilder()
            for (ch in it) {
                if (ch == ' ' && (smart.lastOrNull() == ' ' || smart.isEmpty())) {
                    continue
                } else {
                    smart.append(ch)
                }
            }

            smart.toString().split(" ")
        }

        return ResultUnion(
            part1(format), part2(file.readLines())
        )
    }

    fun part1(lines: List<List<String>>): Long {
        val rows = lines.size - 1
        val columns = lines[0].size
        var sum = 0L

        for (c in 0 until columns) {
            val operator = Operator.search(lines[rows][c].toCharArray()[0])
            var cur = if (operator == Operator.MULTIPLY) 1L else 0L
            for (r in 0 until rows) {
                cur = operator.compute(cur, lines[r][c].toLong())
            }

            sum += cur
        }

        return sum
    }

    fun part2(lines: List<String>): Long {
        if (lines.isEmpty()) return 0L

        val height = lines.size
        val width = lines.maxOfOrNull { it.length } ?: 0
        val grid = lines.map { it.padEnd(width, ' ') }

        var grandTotal = 0L
        val currentBatch = mutableListOf<Long>()
        var currentOperator: Operator? = null
        for (col in width - 1 downTo 0) {
            val isSeparator = (0 until height).all { row -> grid[row][col] == ' ' }

            if (isSeparator) {
                if (currentBatch.isNotEmpty()) {
                    grandTotal += computeList(currentBatch, currentOperator)
                    currentBatch.clear()
                    currentOperator = null
                }
            } else {
                val sb = StringBuilder()
                for (row in 0 until height - 1) {
                    val c = grid[row][col]
                    if (c.isDigit()) sb.append(c)
                }
                if (sb.isNotEmpty()) {
                    currentBatch.add(sb.toString().toLong())
                }

                val opChar = grid[height - 1][col]
                if (opChar == '+' || opChar == '*') {
                    currentOperator = Operator.search(opChar)
                }
            }
        }

        if (currentBatch.isNotEmpty()) {
            grandTotal += computeList(currentBatch, currentOperator)
        }

        return grandTotal
    }

    fun computeList(numbers: List<Long>, op: Operator?): Long {
        val operator = op ?: Operator.ADD
        val initialValue = if (operator == Operator.MULTIPLY) 1L else 0L
        return numbers.fold(initialValue) { acc, next ->
            operator.compute(acc, next)
        }
    }

    enum class Operator {
        ADD {
            override fun compute(a: Long, b: Long): Long {
                return a + b
            }
        },
        MULTIPLY {
            override fun compute(a: Long, b: Long): Long {
                return a * b
            }
        };

        abstract fun compute(a: Long, b: Long): Long

        companion object {
            fun search(char: Char): Operator {
                when (char) {
                    '*' -> {
                        return MULTIPLY
                    }

                    '+' -> {
                        return ADD
                    }
                }

                throw IllegalArgumentException("Bad")
            }
        }
    }
}
