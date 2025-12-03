package sh.miles.aoc.year.y2025

import sh.miles.aoc.utils.ResultUnion
import sh.miles.aoc.year.Day
import java.nio.file.Path
import kotlin.io.path.readLines

object Day3 : Day {
    override fun run(file: Path): ResultUnion {
        val lines = file.readLines().map { str -> str.map { it.digitToInt() }.toList() }
        return ResultUnion(
            lines.sumOf { banks ->
                var first = Pair(-1, 0);
                for ((i, n) in banks.withIndex()) {
                    if (n > first.second) {
                        first = Pair(i, n)
                    }
                }

                var largest = 0
                for ((i, n) in banks.withIndex()) {
                    var tmp = concatIndex(first, Pair(i, n))
                    if (tmp > largest && i != first.first) {
                        largest = tmp
                    }
                }

                largest
            },

            lines.sumOf { banks ->
                val size = banks.size

                val stack = ArrayList<Int>(12)
                var toRemove = size - 12

                for (possible in banks) {
                    while (toRemove > 0 && stack.isNotEmpty() && stack.last() < possible) {
                        stack.removeAt(stack.size - 1);
                        toRemove--;
                    }

                    stack.add(possible);
                }

                while (stack.size > 12) {
                    stack.removeAt(stack.size - 1)
                }

                val result = stack.joinToString("").toLong()
//                println(result)
                result
            }
        );
    }

    fun concatIndex(first: Pair<Int, Int>, second: Pair<Int, Int>): Int {
        if (first.first < second.first) {
            return (first.second * 10) + second.second
        } else {
            return (second.second * 10) + first.second
        }
    }
}
