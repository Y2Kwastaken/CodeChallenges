package sh.miles.aoc.year.y2026

import sh.miles.aoc.utils.ResultUnion
import sh.miles.aoc.utils.grid.Grid
import sh.miles.aoc.utils.grid.GridCoord
import sh.miles.aoc.utils.grid.GridSlope
import sh.miles.aoc.utils.grid.charGridOf
import sh.miles.aoc.year.Day
import java.nio.file.Path
import kotlin.io.path.readLines

object Day3 : Day {
    const val CORNER = '#'
    val LINEAR = GridSlope(1, 1)


    override fun run(file: Path): ResultUnion {
        val grid = charGridOf(file.readLines())
        val coords = grid.findAll(CORNER)
        return ResultUnion(partOne(grid, coords), partTwo(grid, coords))
    }

    fun partOne(grid: Grid<Char>, coords: List<GridCoord>): Int {
        return coords.map { coord ->
            var count = 0

            var next: GridCoord = coord
            var char: Char
            do {
                next = next.withSlope(LINEAR)
                if (!grid.contains(next)) {
                    break
                }
                char = grid[next];
                if (char != CORNER) continue

                val topLeft = GridCoord(coord.x, next.y)
                val topRight = GridCoord(next.x, coord.y)
                if (grid.contains(topLeft) && grid.contains(topRight) && grid[topLeft] == CORNER && grid[topRight] == CORNER) {
                    count++
                }
            } while (grid.contains(next))
            return@map count
        }.sum()
    }

    fun partTwo(grid: Grid<Char>, coords: List<GridCoord>): Int {
        var count = 0

        for (i in coords.indices) {
            val a = coords[i]
            for (j in coords.indices) {
                if (i == j) continue
                val b = coords[j]

                val dx = b.x - a.x
                val dy = b.y - a.y

                val c = GridCoord(b.x - dy, b.y + dx)
                val d = GridCoord(a.x - dy, a.y + dx)

                if (grid.contains(c) && grid.contains(d) &&
                    grid[c] == CORNER && grid[d] == CORNER
                ) {
                    count++
                }
            }
        }

        return count / 4
    }
}
