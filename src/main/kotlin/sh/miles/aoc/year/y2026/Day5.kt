package sh.miles.aoc.year.y2026

import sh.miles.aoc.utils.ResultUnion
import sh.miles.aoc.utils.digits
import sh.miles.aoc.year.Day
import java.nio.file.Path
import java.util.*
import kotlin.io.path.readLines

object Day5 : Day {
    override fun run(file: Path): ResultUnion {
        val stdLib = file.readLines().first().split(" ").map {
            val stripped = it.replace("[", "").replace("]", "")
            if (stripped.contains("->")) {
                val halved = stripped.split("->")
                return@map StdFunc(halved[0].toLong(), halved[1].toLong(), Instruction.SWP)
            } else if (stripped.startsWith("*")) {
                return@map StdFunc(stripped.replace("*", "").toLong(), 0, Instruction.MULT)
            } else if (stripped.startsWith("/")) {
                return@map StdFunc(stripped.replace("/", "").toLong(), 0, Instruction.DIV)
            } else if (stripped.startsWith("oct")) {
                return@map StdFunc(0, 0, Instruction.OCT)
            } else if (stripped.startsWith("bksp")) {
                return@map StdFunc(0, 0, Instruction.BKSP)
            } else {
                return@map StdFunc(stripped.toLong(), 0, Instruction.VAL)
            }
        }.toList()

        return ResultUnion(partOne(stdLib), partTwo(stdLib))
    }

    fun partOne(stdLib: List<StdFunc>): Long {
        val reached = mutableSetOf<List<StdFunc>>()

        build(stdLib, reached, listOf(), 1, 3)
        // program printer
//        for (funcs in reached) {
//            print(compute(funcs).toString() + ": ")
//            for (instr in funcs) {
//                print(instr.toString() + " ")
//            }
//            println()
//        }
        return reached.map { compute(it) }.toSet().sum()
    }

    fun partTwo(stdLib: List<StdFunc>): Long {
        val reached = mutableSetOf(0L)
        val queue = ArrayDeque<Long>()
        queue.add(0L)
        while (queue.isNotEmpty()) {
            val current = queue.removeFirst()

            for (lib in stdLib) {
                if (current == 0L && lib.canNotStart()) continue

                val next = lib.instr.exec.exec(current, lib.a, lib.b)

                if (next !in 0L..9999L) continue

                if (reached.add(next)) {
                    queue.add(next)
                }
            }
        }

        return reached.sum()
    }

    fun build(stdLib: List<StdFunc>, reached: MutableSet<List<StdFunc>>, program: List<StdFunc>, maxSize: Int, maxSizeCap: Int) {
        if (maxSize <= maxSizeCap) {
            // loop while less than or equal to 3
            for (lib in stdLib) {
                if (lib.canNotStart() && maxSize == 1) continue
                val nextEdition = program.toMutableList()
                nextEdition.add(lib)
                reached.add(nextEdition)
                build(stdLib, reached, nextEdition, maxSize + 1, maxSizeCap)
            }
        }
    }

    fun compute(program: List<StdFunc>): Long {
        var start = 0.toLong()
        for ((a, b, instr) in program) {
            start = instr.exec.exec(start, a, b)
        }
        return start
    }

    data class StdFunc(val a: Long, val b: Long, val instr: Instruction) {
        fun canNotStart(): Boolean {
            if (instr == Instruction.SWP && a == 0.toLong()) {
                return false
            }

            return instr.canNotStart
        }

        override fun toString(): String {
            val builder = StringBuilder().append("[")
            if (instr == Instruction.SWP) {
                builder.append(a).append(instr.strSymbol).append(b)
            } else {
                builder.append(instr.strSymbol)
                if (a != 0.toLong()) {
                    builder.append(a)
                }
            }

            return builder.append("]").toString()
        }

        override fun hashCode(): Int {
            return Objects.hash(a, b, instr)
        }
    }

    enum class Instruction(val exec: Exec, val canNotStart: Boolean, val strSymbol: String) {
        VAL({ on: Long, a: Long, b: Long ->
            (on * 10) + a
        }, false, ""),
        MULT({ on: Long, a: Long, b: Long ->
            on * a
        }, true, "*"),
        DIV({ on: Long, a: Long, b: Long ->
            on / a
        }, true, "/"),
        SWP({ on: Long, a: Long, b: Long ->
            on.toString().replace(a.toString(), b.toString()).toLong()
        }, false, "->"),
        OCT({ on: Long, a: Long, b: Long ->
            on.toString(8).toLong()
        }, true, "oct"),
        BKSP({ on: Long, a: Long, b: Long ->
            on / 10
        }, true, "bksp");

        override fun toString(): String {
            return this.strSymbol
        }
    }

    fun interface Exec {
        fun exec(on: Long, a: Long, b: Long): Long
    }
}
