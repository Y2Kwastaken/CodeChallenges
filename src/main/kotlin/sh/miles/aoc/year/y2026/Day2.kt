package sh.miles.aoc.year.y2026

import sh.miles.aoc.utils.ResultUnion
import sh.miles.aoc.year.Day
import java.nio.file.Path
import kotlin.io.path.readLines

object Day2 : Day {
    override fun run(file: Path): ResultUnion {
        val instr = file.readLines().first()
        return ResultUnion(partOne(instr), partTwo(instr))
    }

    fun partOne(instr: String): Int {
        var total = 0
        for (ch in instr) {
            val cur = total.toColor()
            val to = ch.toColor()
            total += cur.distanceFrom(to)
        }
        return total
    }

    fun partTwo(instr: String): Int {
        var ret = instr.toList().asSequence().map { it.toColor() }
            .groupBy { it }
            .toList()
            .sortedBy { it.first }
            .toMutableList()
        val current = ret.removeFirst()
        ret = ret.sortedByDescending { current.first.distanceFrom(current.first) }.toMutableList()

        val order = ArrayList<Pair<Color, List<Color>>>()
        order.add(current)
        while (ret.isNotEmpty()) {
            order.add(ret.removeLast())
        }

        return partOne(
            order.toList()
                .flatMap {
                    it.second
                        .map { color -> color.char }
                }
                .joinToString("")
        )
    }

    fun Char.toColor(): Color {
        return when (this) {
            'r' -> Color.RED
            'o' -> Color.ORANGE
            'y' -> Color.YELLOW
            'g' -> Color.GREEN
            'b' -> Color.BLUE
            'v' -> Color.VIOLET
            else -> throw IllegalStateException("no color for $this")
        }
    }

    fun Int.toColor(): Color {
        return when (this % 6) {
            0 -> Color.RED
            1 -> Color.ORANGE
            2 -> Color.YELLOW
            3 -> Color.GREEN
            4 -> Color.BLUE
            5 -> Color.VIOLET
            else -> throw IllegalStateException("no color for $this")
        }
    }

    enum class Color(val char: Char) {
        RED('r'),
        ORANGE('o'),
        YELLOW('y'),
        GREEN('g'),
        BLUE('b'),
        VIOLET('v');

        fun distanceFrom(color: Color): Int {
            var distance = (color.ordinal - this.ordinal)
            if (distance < 1) {
                distance += (VIOLET.ordinal + 1)
            }

            return distance
        }
    }
}
