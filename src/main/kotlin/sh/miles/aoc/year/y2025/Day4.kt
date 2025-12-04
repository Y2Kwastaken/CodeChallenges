package sh.miles.aoc.year.y2025

import sh.miles.aoc.utils.ResultUnion
import sh.miles.aoc.utils.grid.Grid
import sh.miles.aoc.utils.grid.GridCoord
import sh.miles.aoc.utils.grid.GridDirection
import sh.miles.aoc.utils.grid.charGridOf
import sh.miles.aoc.year.Day
import java.nio.file.Path
import kotlin.io.path.readLines

object Day4 : Day {
    override fun run(file: Path): ResultUnion {
        val grid = charGridOf(file.readLines())

        return ResultUnion(part1(grid.copy()), part2(grid.copy()))
    }

    fun search(grid: Grid<Char>): List<GridCoord> {
        return grid.findAll('@').filter {
            grid.collectAround(it, GridDirection.ALL_DIRECTIONS)
                .filter { pos -> grid[pos] == '@' }.size < 4
        }
    }

    fun part1(grid: Grid<Char>): Int {
        return search(grid).size
    }

    fun part2(grid: Grid<Char>): Int {
        var sum = 0
        var last = 0
        do {
            val cur = search(grid)
            last = cur.size
            sum += cur.size
            cur.forEach { grid[it] = '.' }

        } while (last != 0);
        return sum
    }
}
