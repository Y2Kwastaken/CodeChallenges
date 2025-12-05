package sh.miles.aoc.year.y2025

import sh.miles.aoc.utils.ResultUnion
import sh.miles.aoc.utils.split
import sh.miles.aoc.year.Day
import java.math.BigInteger
import java.nio.file.Path
import kotlin.io.path.readLines
import kotlin.math.max
import kotlin.math.min

object Day5 : Day {
    override fun run(file: Path): ResultUnion {
        val split = file.readLines().split("")
        val nums = split[1].map { it.toLong() }
        val ranges = split[0].map {
            val range = it.split("-")
            range[0].toLong()..range[1].toLong()
        }



        return ResultUnion(
            nums.sumOf { if (it.contained(ranges)) 1 else 0 },
            mergeBigRanges(ranges.map {
                BigRange(it.first.toBigInteger(), it.last.toBigInteger())
            }).sumOf { it.end + 1.toBigInteger() - it.start }
        )
    }

    fun LongRange.overlaps(range: LongRange): Boolean {
        return max(this.min(), range.min()) < min(this.max(), range.max())
    }

    data class BigRange(val start: BigInteger, val end: BigInteger)

    fun mergeBigRanges(ranges: List<BigRange>): List<BigRange> {
        if (ranges.isEmpty()) return emptyList()

        val sorted = ranges.sortedBy { it.start }
        val result = mutableListOf<BigRange>()

        var current = sorted.first()

        for (next in sorted.drop(1)) {
            if (next.start <= current.end) {
                current = BigRange(
                    current.start,
                    current.end.max(next.end)
                )
            } else {
                result += current
                current = next
            }
        }

        result += current
        return result
    }

    fun Long.contained(ranges: List<LongRange>): Boolean {
        for (longs in ranges) {
            if (longs.contains(this)) {
                return true;
            }
        }

        return false
    }
}
