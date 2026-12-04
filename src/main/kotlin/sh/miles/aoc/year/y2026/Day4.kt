package sh.miles.aoc.year.y2026

import sh.miles.aoc.utils.ResultUnion
import sh.miles.aoc.year.Day
import java.nio.file.Path
import kotlin.io.path.readLines

object Day4 : Day {
    val colors = listOf('r', 'o', 'y', 'g', 'b', 'v')

    override fun run(file: Path): ResultUnion {
        val codes = file.readLines()

        return ResultUnion(codes.sumOf { cost(it) }, 0)
    }

    fun cost(str: String): Int {
        if (str.contains("?")) {
            return replaceColors(str).minOf { cost(it) }
        }

        for ([j, _] in str.withIndex()) {
            if (verifySubexpression(str, j + 1)) {
                return j + 1
            }
        }

        return -1
    }

    fun replaceColors(str: String): List<String> {
        return colors.map { str.replaceFirst('?', it) }
    }

    fun verifySubexpression(str: String, exprEnd: Int): Boolean {
        var eval = str
        val subExpr = str.subSequence(0, exprEnd)
        while (eval.isNotEmpty()) {
            for ([i, _] in subExpr.withIndex()) {
                if (eval[0] == subExpr[i]) {
                    eval = eval.substring(1)
                    if (eval.isEmpty()) {
                        return true
                    }
                } else {
                    return false
                }
            }
        }

        return true
    }


}
