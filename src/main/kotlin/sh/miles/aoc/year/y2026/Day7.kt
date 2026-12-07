package sh.miles.aoc.year.y2026

import sh.miles.aoc.utils.ResultUnion
import sh.miles.aoc.utils.grid.GridCoord
import sh.miles.aoc.year.Day
import java.nio.file.Path
import kotlin.io.path.readLines

object Day7 : Day {
    override fun run(file: Path): ResultUnion {
        val instrs = parseInput(file)

        return ResultUnion(partOne(instrs), partTwo(instrs.toMutableMap()))
    }

    fun parseInput(file: Path): Map<String, Instr> {
        return file.readLines().map {
            val [left, right] = it.replace(" is ", "|").replace(" and ", ",").split("|")
            val instr: Instr
            // println("$left -> [$right]")
            if (right.startsWith("at")) {
                val coord = parseCoord(right.replace("at ", ""))
                instr = Instr(left, coord, listOf(), InstrType.DIRECT)
            } else if (right.startsWith("between")) {
                val [lId, rId] = right.replace("between ", "").split(",")
                instr = Instr(left, null, listOf(lId, rId), InstrType.BETWEEN)
            } else {
                val [coordString, depend] = right.split(" from ")
                val coord = parseCoord(coordString)
                instr = Instr(depend, coord, listOf(depend), InstrType.OFFSET)
            }
            // println("$left -> [$instr]")
            Pair(left, instr)
        }.associate { (val first, val second) -> first to second }
    }

    fun partOne(instrs: Map<String, Instr>): String {
        val shovel = instrs["SHOVEL"]!!
        (val x, val y) = spin(shovel, instrs, mutableMapOf())
        return "$x,$y"
    }

    fun partTwo(instrs: MutableMap<String, Instr>): String {
        return "python script using z3"
    }

    fun spin(origin: Instr, globals: Map<String, Instr>, evaluated: MutableMap<String, GridCoord>): GridCoord {
        when (origin.type) {
            InstrType.DIRECT -> return origin.coord!!
            InstrType.OFFSET -> {
                if (evaluated.containsKey(origin.id)) {
                    return evaluated[origin.id]!!
                }
                val offset = origin.coord!!
                val dependency = origin.dependencies[0]
                if (!globals.containsKey(dependency)) {
                    throw IllegalStateException("no global dependency $dependency is known!")
                }
                return spin(globals[dependency]!!, globals, evaluated).withChanges(offset.x, offset.y)
            }

            InstrType.BETWEEN -> {
                if (evaluated.containsKey(origin.id)) {
                    return evaluated[origin.id]!!
                }
                (val x1 = x, val y1 = y) = spin(globals[origin.dependencies[0]]!!, globals, evaluated)
                (val x2 = x, val y2 = y) = spin(globals[origin.dependencies[1]]!!, globals, evaluated)
                val midPoint = GridCoord((x1 + x2) / 2, (y1 + y2) / 2)
                evaluated[origin.id] = midPoint
                return midPoint
            }

            else -> {
                throw IllegalStateException("unknown instr ${origin.type}")
            }
        }
    }

    fun parseCoord(string: String): GridCoord {
        val [left, right] = string.split(",").map { it.replace("+", "").toInt() }
        return GridCoord(left, right)
    }

    enum class InstrType {
        DIRECT,
        OFFSET,
        BETWEEN
    }

    data class Instr(val id: String, val coord: GridCoord?, val dependencies: List<String>, val type: InstrType?)
}
