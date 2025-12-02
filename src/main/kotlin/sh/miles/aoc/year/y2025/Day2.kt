package sh.miles.aoc.year.y2025

import sh.miles.aoc.utils.ResultUnion
import sh.miles.aoc.year.Day
import java.nio.file.Path
import kotlin.io.path.readLines
import kotlin.math.ceil
import kotlin.math.floor
import kotlin.math.log10
import kotlin.math.max
import kotlin.math.min
import kotlin.math.pow

object Day2 : Day {
    override fun run(file: Path): ResultUnion {
        val part1 = file.readLines().joinToString(",").split(",").map {
            val tmp = it.split("-")
            Pair(tmp[0].toLong(), tmp[1].toLong())
        }.sumOf {
            val a = it.first
            val b = it.second
            val da = a.digits()
            val db = b.digits()
            val kmin = ceil(da / 2.0).toInt();
            val kmax = db / 2

            var total: Long = 0
            for (k in kmin..kmax) {
                val Mk = 10.0.pow(k).toLong() + 1
                val xmin = ceil(a / Mk.toDouble()).toInt()
                val xmax = floor(b / Mk.toDouble()).toInt()
                val xlow = max(10.0.pow(k - 1).toInt(), xmin)
                val xhigh = min(10.0.pow(k).toInt() - 1, xmax)
                if (xlow > xhigh) continue

                for (x in xlow..xhigh) {
                    val N = x.toLong() * Mk
                    total += N
                }
            }

            total
        }
        val part2 = file.readLines().joinToString(",").split(",").map {
            val tmp = it.split("-")
            Pair(tmp[0].toLong(), tmp[1].toLong())
        }.sumOf {
            val A = it.first
            val B = it.second
            var total: Long = 0

            for (N in A..B) {
                val s = N.toString()
                val len = N.digits()
                var invalid = false

                for (k in 1..len / 2) {
                    if (len % k != 0) continue
                    val n = len / k
                    val block = s.take(k)
                    val repeated = block.repeat(n)
                    if (repeated == s) {
                        invalid = true
                        break
                    }
                }

                if (invalid) total += N
            }

            total
        }
        return ResultUnion(part1, part2)
    }

    fun pow10(n: Int): Long {
        var result = 1L
        repeat(n) { result *= 10L }
        return result
    }

    fun Long.digits(): Int {
        return floor(log10(this.toDouble()) + 1).toInt()
    }
}
