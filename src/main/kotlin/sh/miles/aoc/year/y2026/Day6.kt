package sh.miles.aoc.year.y2026

import sh.miles.aoc.utils.ResultUnion
import sh.miles.aoc.year.Day
import java.nio.file.Path
import kotlin.io.path.readLines

object Day6 : Day {
    private val EMPTY_VALUE = 0

    override fun run(file: Path): ResultUnion {
        val adjmtrx = parseInput(file, 2026)

        return ResultUnion(partOne(adjmtrx), partTwo(adjmtrx))
    }

    // idea
    // find corner's which are nodes that have only 2 outgoing edges, this is characteristic of ONLY corner pieces
    // when a graph is not allowed to have diagnol edges (only orthogonal)
    // run 4x BFS on corners, the center is the node which all corner nodes take equal number of steps to get to
    // e.g. in the example 2 steps each. Guarentees center by enforcing strictly all 4. Problem, we need to run BFS
    // to find what node they are all at
    fun partOne(adjmtrx: Array<IntArray>): Int {
        val corners = adjmtrx.withIndex()
            .filter { it.value.count { edge -> edge == 1 } == 2 }
            .map { it.index }

        val distances = corners.map { bfs(adjmtrx, it) }

        for (i in adjmtrx.indices) {
            val distance = distances[0][i]

            if (distance != -1 && distances.all { it[i] == distance }) {
                return i + 1
            }
        }

        return -1
    }

    fun partTwo(adjmtrx: Array<IntArray>): Pair<Int, Int> {
        // Manhattan geometry graph distances
        // https://www.geeksforgeeks.org/data-science/manhattan-distance/
        val corners = adjmtrx.indices.filter { node ->
            adjmtrx[node].count { it == 1 } == 2
        }

        check(corners.size == 4) {
            "Expected 4 corners, found ${corners.size}"
        }

        val origin = corners[0]
        val d0 = bfs(adjmtrx, origin)
        val opposite = corners.maxBy { d0[it] }
        val adjacent = corners.filter {
            it != origin && it != opposite
        }

        val cornerX = adjacent[0]
        val cornerY = adjacent[1]

        val dx = bfs(adjmtrx, cornerX)
        val dy = bfs(adjmtrx, cornerY)

        val side = d0[cornerX] + 1
        val coordinates = Array(adjmtrx.size) { Pair(-1, -1) }

        for (i in adjmtrx.indices) {
            val x = (d0[i] - dx[i] + side - 1) / 2
            val y = (d0[i] - dy[i] + side - 1) / 2

            coordinates[i] = x to y
        }
        val anchors = listOf(
            0 to (47 to 30),
            1 to (29 to 59),
            2 to (56 to 35)
        )
        for (swap in listOf(false, true)) {
            for (sx in listOf(-1, 1)) {
                for (sy in listOf(-1, 1)) {
                    fun transform(x: Int, y: Int): Pair<Int, Int> {
                        val a = if (swap) y else x
                        val b = if (swap) x else y
                        return (sx * a) to (sy * b)
                    }
                    val [lx1, ly1] = coordinates[0]
                    val [tx1, ty1] = transform(lx1, ly1)

                    val offsetX = 47 - tx1
                    val offsetY = 30 - ty1
                    val valid = anchors.drop(1).all { [id, expected] ->
                        val [lx, ly] = coordinates[id]
                        val [tx, ty] = transform(lx, ly)

                        tx + offsetX == expected.first &&
                                ty + offsetY == expected.second
                    }
                    if (valid) {
                        val [lx, ly] = coordinates[2025]
                        val [tx, ty] = transform(lx, ly)

                        return (tx + offsetX) to (ty + offsetY)
                    }
                }
            }
        }

        return Pair(-1, -1)
    }

    fun bfs(adjmtrx: Array<IntArray>, from: Int): IntArray {
        val distances = IntArray(adjmtrx.size) { -1 }
        val queue = ArrayDeque<Int>()

        distances[from] = 0
        queue.addLast(from)

        while (queue.isNotEmpty()) {
            val current = queue.removeFirst()

            for (i in adjmtrx[current].indices) {
                if (adjmtrx[current][i] == 1 && distances[i] == -1) {
                    distances[i] = distances[current] + 1
                    queue.addLast(i)
                }
            }
        }

        return distances
    }

    fun parseInput(file: Path, size: Int): Array<IntArray> {
        val adjacencyMatrix = Array(size) { IntArray(size) }
        adjacencyMatrix.forEach { it.fill(EMPTY_VALUE, 0, it.size - 1) }
        file.readLines().forEach { line ->
            val [key, values] = line.split("-")
//            if (key.toInt() >= size) {
//                println(line)
//            }
//            values.split(",").map { it.toInt() }.filter { it >= size }.forEach { _ -> println(line) }
            values.split(",").forEach { value ->
                adjacencyMatrix[key.toInt() - 1][value.toInt() - 1] = 1
                adjacencyMatrix[value.toInt() - 1][key.toInt() - 1] = 1
            }
        }

        return adjacencyMatrix
    }

    fun printInput(arr: Array<IntArray>) {
        print("C|")
        for (i in 0 until arr.size) {
            print(i + 1)
            if (i < arr.size - 1) {
                print("|")
            }
        }
        println()

        for ([index, ints] in arr.withIndex()) {
            print(index + 1)
            print("|")
            for ((index, value) in ints.withIndex()) {
                print(value)
                if (index < ints.size - 1) {
                    print("|")
                }
            }
            println()
        }
    }
}
