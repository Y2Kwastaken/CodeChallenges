package sh.miles.aoc.year.y2025

import sh.miles.aoc.utils.ResultUnion
import sh.miles.aoc.utils.grid.Grid
import sh.miles.aoc.utils.grid.GridCoord
import sh.miles.aoc.utils.grid.GridDirection
import sh.miles.aoc.utils.grid.charGridOf
import sh.miles.aoc.year.Day
import java.nio.file.Path
import kotlin.io.path.readLines

object Day7 : Day {
    val NORTH = listOf(GridDirection.NORTH)
    val SIDES = listOf(GridDirection.EAST, GridDirection.WEST)

    override fun run(file: Path): ResultUnion {
        val grid = charGridOf(file.readLines())
        val part1 = simulate(grid.copy())

        return ResultUnion(
            part1.findAll('^').filter { part1[it.withDirection(GridDirection.NORTH)] == '|' }.size,
            part2(part1)
        )
    }

    fun simulate(grid: Grid<Char>): Grid<Char> {
        val origin = grid.findFirstOrThrow('S')

        for (y in origin.y + 1 until grid.height) {
            for (x in 0 until grid.width) {
                val coord = GridCoord(x, y)
                val above = grid[grid.collectAround(coord, NORTH)[0]]
                if (grid[coord] == '^') {
                    grid.collectAround(coord, SIDES).forEach { grid[it] = '|' }
                } else if (above == '|' || above == 'S') {
                    grid[coord] = '|'
                }
            }
        }

        return grid
    }

    fun part2(grid: Grid<Char>): Long {
        val paths = Array(grid.height) { LongArray(grid.width) }
        val startNode = grid.findFirstOrThrow('S')
        paths[startNode.y][startNode.x] = 1L
        for (y in 0 until grid.height - 1) {
            for (x in 0 until grid.width) {
                val activeTimelines = paths[y][x]
                if (activeTimelines == 0L) continue
                val curr = GridCoord(x, y)

                if (grid[curr] == 'S' || grid[curr] == '|') {
                    val target = GridCoord(x, y + 1)
                    if (grid.contains(target) && grid[target] != '.') {
                        paths[target.y][target.x] += activeTimelines
                    }
                } else if (grid[curr] == '^') {
                    val leftTarget = GridCoord(x - 1, y + 1)
                    val rightTarget = GridCoord(x + 1, y + 1)

                    if (grid.contains(leftTarget) && grid[leftTarget] != '.') {
                        paths[leftTarget.y][leftTarget.x] += activeTimelines
                    }

                    if (grid.contains(rightTarget) && grid[rightTarget] != '.') {
                        paths[rightTarget.y][rightTarget.x] += activeTimelines
                    }
                }
            }
        }

        return paths[grid.height - 1].sum()
    }
}
