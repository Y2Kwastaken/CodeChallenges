package sh.miles.aoc.year.y2025

import sh.miles.aoc.utils.ResultUnion
import sh.miles.aoc.year.Day
import java.nio.file.Path
import kotlin.io.path.readLines
import kotlin.math.pow
import kotlin.math.roundToInt
import kotlin.math.sqrt

object Day8 : Day {
    data class Coord3D(val x: Int, val y: Int, val z: Int) {
        fun distance(other: Coord3D): Int {
            return sqrt(
                (x.toDouble() - other.x.toDouble()).pow(2.0) + (y.toDouble() - other.y.toDouble()).pow(2.0) + (z.toDouble() - other.z.toDouble()).pow(
                    2.0
                )
            ).roundToInt()
        }
    }

    override fun run(file: Path): ResultUnion {
        val boxes = file.readLines().map {
            val split = it.split(",")
            Coord3D(split[0].toInt(), split[1].toInt(), split[2].toInt())
        }


        return ResultUnion(
            part1(boxes),
            part2(boxes)
        )
    }

    fun part1(boxes: List<Coord3D>): Long {
        val allPairs = ArrayList<Triple<Int, Int, Int>>()

        for (i in boxes.indices) {
            for (j in i + 1 until boxes.size) {
                val dist = boxes[i].distance(boxes[j])
                allPairs.add(Triple(i, j, dist))
            }
        }
        allPairs.sortBy { it.third }
        val parent = IntArray(boxes.size) { it }

        val limit = boxes.size

        for (k in 0 until limit) {
            if (k >= allPairs.size) break
            val (indexA, indexB, _) = allPairs[k]

            val rootA = find(indexA, parent)
            val rootB = find(indexB, parent)

            if (rootA != rootB) {
                parent[rootA] = rootB
            }
        }

        val groupSizes = HashMap<Int, Int>()
        for (i in boxes.indices) {
            val root = find(i, parent)
            groupSizes[root] = groupSizes.getOrDefault(root, 0) + 1
        }

        val sizes = groupSizes.values.sortedDescending()

        if (sizes.isEmpty()) return 0

        var result = 1L
        for (i in 0 until minOf(3, sizes.size)) {
            result *= sizes[i]
        }

        return result
    }

    fun find(i: Int, parent: IntArray): Int {
        var root = i
        while (parent[root] != root) {
            root = parent[root]
        }
        var curr = i
        while (curr != root) {
            val next = parent[curr]
            parent[curr] = root
            curr = next
        }
        return root
    }

    fun part2(boxes: List<Coord3D>): Long {
        val edges = mutableListOf<Triple<Int, Int, Int>>()
        for (i in boxes.indices) {
            for (j in i + 1 until boxes.size) {
                val dist = boxes[i].distance(boxes[j])
                edges.add(Triple(i, j, dist))
            }
        }

        edges.sortBy { it.third }

        val parent = IntArray(boxes.size) { it }
        var components = boxes.size

        for ((u, v, _) in edges) {
            val ru = find(u, parent)
            val rv = find(v, parent)

            if (ru != rv) {
                parent[ru] = rv
                components--
            }

            if (components == 1) {
                return boxes[u].x.toLong() * boxes[v].x.toLong()
            }
        }

        return 0L
    }

}
