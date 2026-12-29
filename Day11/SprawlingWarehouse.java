package Day11;

import java.io.*;
import java.nio.file.*;
import java.util.*;

public class SprawlingWarehouse {

    public static void main(String[] args) throws IOException {
        List<String> instructions = Files.readAllLines(
            Path.of("Day11/input.txt")
        );

        long acc = 2026;

        for (String line : instructions) {
            line = line.trim();

            if (line.isEmpty()) {
                continue;
            }

            String[] parts = line.split(" if ");

            String operation = parts[0].trim();

            boolean execute = true;

            if (parts.length == 2) {
                String[] condition = parts[1].trim().split(" ");

                String operator = condition[1];
                long value = Long.parseLong(condition[2]);

                if (operator.equals("<")) {
                    execute = acc < value;
                } else {
                    execute = acc > value;
                }
            }

            if (!execute) {
                continue;
            }

            String[] expression = operation.split(" = ")[1].trim().split(" ");

            String operand = expression[1];

            if (operand.equals("+")) {
                acc += Long.parseLong(expression[2]);
            } else {
                acc = Long.parseLong(expression[0]) - acc;
            }
        }

        System.out.println(acc);
    }
}
