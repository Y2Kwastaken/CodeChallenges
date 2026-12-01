package sh.miles.aoc.year.y2026

import sh.miles.aoc.utils.ResultUnion
import sh.miles.aoc.year.Day
import java.nio.file.Path
import kotlin.io.path.readLines

object Day1 : Day {
    override fun run(file: Path): ResultUnion {
        val lines = file.readLines()
        return ResultUnion(
            part(lines).reversed().take(3).reduce(Int::times),
            part(lines).take(3).reduce(Int::times),
        )
    }

    fun part(lines: List<String>): List<Int> {
        return lines.map(String::toInt).groupingBy { it }
            .eachCount().toList()
            .sortedBy { it.second }
            .map { it.first }
    }

}
