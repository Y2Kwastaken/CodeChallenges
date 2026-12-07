""" Man Oh Boy I Love Linear Algebra Oh Boy Oh Boy!! """
import re
import sys
from pathlib import Path

from z3 import Or, Real, Solver, sat

DEFAULT_INPUT = Path(__file__).resolve().parents[8] / "challenges" / "2026" / "day7.txt"

vars_ = {}


def pos(name):
    if name not in vars_:
        vars_[name] = (Real(f"{name}_x"), Real(f"{name}_y"))
    return vars_[name]


s = Solver()
path = Path(sys.argv[1]) if len(sys.argv) > 1 else DEFAULT_INPUT
for line in path.read_text().splitlines():
    if m := re.fullmatch(r"(\w+) is at (-?\d+),(-?\d+)", line):
        (ax, ay), x, y = pos(m[1]), int(m[2]), int(m[3])
        s.add(ax == x, ay == y)
    elif m := re.fullmatch(r"(\w+) is ([+-]\d+),([+-]\d+) from (\w+)", line):
        (ax, ay), dx, dy, (bx, by) = pos(m[1]), int(m[2]), int(m[3]), pos(m[4])
        s.add(ax == bx + dx, ay == by + dy)
    elif m := re.fullmatch(r"(\w+) is between (\w+) and (\w+)", line):
        (ax, ay), (bx, by), (cx, cy) = pos(m[1]), pos(m[2]), pos(m[3])
        s.add(2 * ax == bx + cx, 2 * ay == by + cy)
    elif line.strip():
        raise ValueError(f"bad line: {line}")


def solve(name):
    x, y = vars_[name]
    assert s.check() == sat
    m = s.model()
    ans = (m[x], m[y])
    return f"{ans[0]},{ans[1]}"


print("Part 2:", solve("X"))
