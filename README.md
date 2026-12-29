# Advent of Code 2026

My solutions to [Advent of Code 2026](https://adventofcode.com/2026), written in Java.

## Progress

| Day | Part 1 | Part 2 |
|----:|--------|--------|
| 1 | [`TopKFrequent`](Day01/TopKFrequent.java) | [`LeastKFrequent`](Day01/LeastKFrequent.java) |
| 2 | [`FulminatingFarmland`](Day02/FulminatingFarmland.java) | [`FulminatingFarmland2`](Day02/FulminatingFarmland2.java) |
| 3 | [`FoggyForest`](Day03/FoggyForest.java) | [`FoggyForest2`](Day03/FoggyForest2.java) |
| 4 | [`PerilousPier`](Day04/PerilousPier.java) | [`PerilousPier2`](Day04/PerilousPier2.java) |
| 5 | [`RhythmicFactory`](Day05/RhythmicFactory.java) | [`RhythmicFactory2`](Day05/RhythmicFactory2.java) |
| 6 | [`ObscureAirfield`](Day06/ObscureAirfield.java) | [`ObscureAirfield2`](Day06/ObscureAirfield2.java) |
| 7 | [`LavaFlows`](Day07/LavaFlows.java) | [`LavaFlows2`](Day07/LavaFlows2.java) |
| 8 | [`WordPass`](Day08/WordPass.java) | |
| 9 | [`PeacefulParlour`](Day09/PeacefulParlour.java) | |
| 10 | [`IcyExpanse`](Day10/IcyExpanse.java) | [`IcyExpense2`](Day10/IcyExpense2.java) |
| 11 | [`SprawlingWarehouse`](Day11/SprawlingWarehouse.java) | [`SprawlingWarehouse2`](Day11/SprawlingWarehouse2.java) |


## Layout

```text
.
├── Day<N>/
│   ├── <Puzzle>.java     # part 1
│   ├── <Puzzle>2.java    # part 2
│   └── input.txt         # puzzle input
└── README.md
```

Each day is its own Java package (`package Day<N>;`).

## Running

Requires JDK 17 or newer. From the repository root:

```bash
javac -d out Day11/*.java
java -cp out Day11.SprawlingWarehouse
java -cp out Day11.SprawlingWarehouse2
```

Most solutions read `Day<N>/input.txt`, so run them from the repository root. The Day 1 solutions read `input.txt` from the current directory, so run those from inside `Day1/`:

```bash
cd Day1
javac -d ../out *.java
java -cp ../out Day1.TopKFrequent
```

## Notes

- Puzzle inputs are personal to each account. The `input.txt` files here are for reference only.
