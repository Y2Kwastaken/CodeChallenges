package sh.miles.aoc.year.y2025

import sh.miles.aoc.utils.ResultUnion
import sh.miles.aoc.year.Day
import java.nio.file.Path
import kotlin.io.path.readLines

object Day1 : Day {
    override fun run(file: Path): ResultUnion {
        file.readLines()
            .map { Pair(it[0], it.substring(1).toInt()) }
            .forEach {
//                print("${it.first}${it.second}")
                if (it.first == 'L') Dial.left(it.second) else Dial.right(it.second)
//                println(" ${Dial.count}")
            }
        return ResultUnion(Dial.tracker, Dial.tracker2)
    }

    object Dial {
        const val MAX: Int = 99;
        const val RANGE = MAX + 1;

        var count: Int = 50
        var tracker: Int = 0
        var tracker2: Int = 0

        fun left(amount: Int) {
            val old = count
            count = (count - amount).floorMod(RANGE)
            if (count == 0) tracker++

            // part 2
            tracker2 += amount / RANGE
            val r = amount % RANGE
            if (old in 1..r) {
                tracker2++
            }
        }

        fun right(amount: Int) {
            val old = count
            count = (count + amount).floorMod(RANGE)
            if (count == 0) tracker++

            tracker2 += (old + amount) / RANGE
        }
    }

    private fun Int.floorMod(mod: Int): Int =
        ((this % mod) + mod) % mod
}
