
package Day11;

import java.io.*;
import java.nio.file.*;
import java.util.*;

public class SprawlingWarehouse2 {

    static class Interval {
        long low, high;

        Interval(long low, long high) {
            this.low = low;
            this.high = high;
        }
    }

    static void add(List<Interval> intervals, long low, long high) {
        if (low <= high) {
            intervals.add(new Interval(low, high));
        }
    }

    static List<Interval> merge(List<Interval> intervals) {
        intervals.sort(Comparator.comparingLong(a -> a.low));

        List<Interval> merged = new ArrayList<>();

        for (Interval current : intervals) {
            if (merged.isEmpty()) {
                merged.add(current);
                continue;
            }

            Interval last = merged.get(merged.size() - 1);

            if (current.low <= last.high + 1) {
                last.high = Math.max(last.high, current.high);
            } else {
                merged.add(current);
            }
        }

        return merged;
    }

    public static void main(String[] args) throws IOException {

        List<String> instructions = Files.readAllLines(
            Path.of("Day11/input.txt")
        );

        List<Interval> possible = new ArrayList<>();
        possible.add(new Interval(2026, 2026));

        for (int i = instructions.size() - 1; i >= 0; i--) {

            String line = instructions.get(i).trim();

            if (line.isEmpty()) {
                continue;
            }

            String[] parts = line.split(" if ");
            String operation = parts[0].trim();

            boolean hasCondition = parts.length == 2;
            String operator = "";
            long threshold = 0;

            if (hasCondition) {
                String[] condition = parts[1].trim().split("\\s+");
                operator = condition[1];
                threshold = Long.parseLong(condition[2]);
            }

            String[] expression = operation.split(" = ")[1]
                    .trim().split("\\s+");

            boolean addition = expression[0].equals("acc");

            long value = Long.parseLong(
                addition ? expression[2] : expression[0]
            );

            List<Interval> previous = new ArrayList<>();

            for (Interval interval : possible) {

                long low = interval.low;
                long high = interval.high;


                long beforeLow;
                long beforeHigh;

                if (addition) {
                    beforeLow = low - value;
                    beforeHigh = high - value;
                } else {
                    beforeLow = value - high;
                    beforeHigh = value - low;
                }

                if (hasCondition) {
                    if (operator.equals("<")) {
                        beforeHigh = Math.min(
                            beforeHigh, threshold - 1
                        );
                    } else {
                        beforeLow = Math.max(
                            beforeLow, threshold + 1
                        );
                    }
                }

                add(previous, beforeLow, beforeHigh);

                if (hasCondition) {
                    if (operator.equals("<")) {
                        add(previous, Math.max(low, threshold), high);
                    } else {
                        add(previous, low, Math.min(high, threshold));
                    }
                }
            }

            possible = merge(previous);
        }

        long answer = 0;

        for (Interval interval : possible) {
            answer += interval.high - interval.low + 1;
        }

        System.out.println(answer);
    }
}
