package sh.miles.aoc.year.y2025

import sh.miles.aoc.utils.ResultUnion
import sh.miles.aoc.utils.grid.CHAR_ARRAY_BUILDER
import sh.miles.aoc.utils.grid.GridCoord
import sh.miles.aoc.utils.grid.gridOf
import sh.miles.aoc.year.Day
import java.nio.file.Path
import kotlin.io.path.readLines

object Day9 : Day {
    override fun run(file: Path): ResultUnion {
        val coords = file.readLines().map {
            val split = it.split(",")
            GridCoord(split[0].toInt(), split[1].toInt())
        }

        return ResultUnion(
            part1(coords),
            part2(coords)
        )
    }

    fun part1(coords: List<GridCoord>): Long {
        var largest = 0L
        for (f in coords) {
            for (s in coords) {
                val area = f.iarea(s)
                if (area > largest) {
                    largest = area
                }
            }
        }

        return largest
    }

    fun part2(coords: List<GridCoord>): Long {
        val grid = gridOf('.', 20, 20, CHAR_ARRAY_BUILDER)
        coords.forEach { grid[it] = '#' }
        // chopped I'm good
        return 0
    }
}
