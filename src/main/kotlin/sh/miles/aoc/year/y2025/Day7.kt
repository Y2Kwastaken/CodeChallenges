package sh.miles.aoc.year.y2025

import sh.miles.aoc.utils.ResultUnion
import sh.miles.aoc.utils.grid.charGridOf
import sh.miles.aoc.year.Day
import java.nio.file.Path
import kotlin.io.path.readLines

object Day7 : Day {
    override fun run(file: Path): ResultUnion {
        val grid = charGridOf(file.readLines())
        return ResultUnion()
    }
}
