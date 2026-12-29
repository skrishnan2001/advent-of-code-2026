package Day05;

import java.math.BigInteger;
import java.nio.file.*;
import java.util.*;

public class RhythmicFactory {

    static final int MAX_PRESSES = 3;

    static BigInteger apply(BigInteger num, String button) {

        if (button.startsWith("[*")) {
            BigInteger multiplier = new BigInteger(
                button.substring(2, button.length() - 1)
            );
            return num.multiply(multiplier);
        }

        if (button.startsWith("[/")) {
            BigInteger divisor = new BigInteger(
                button.substring(2, button.length() - 1)
            );
            return num.divide(divisor);
        }

        if (button.equals("[oct]")) {
            return new BigInteger(num.toString(8));
        }

        if (button.equals("[bksp]")) {
            return num.divide(BigInteger.TEN);
        }

        if (button.contains("->")) {
            String[] parts = button.substring(
                1, button.length() - 1
            ).split("->");

            char from = parts[0].charAt(0);
            char to = parts[1].charAt(0);

            String result = num.toString().replace(from, to);
            return new BigInteger(result);
        }

        String digit = button.substring(
            1, button.length() - 1
        );

        if (num.equals(BigInteger.ZERO)) {
            return new BigInteger(digit);
        }

        return new BigInteger(num.toString() + digit);
    }

    public static void main(String[] args) throws Exception {

        String input = Files.readString(
            Path.of("Day5/input.txt")
        );

        String[] buttons = input.trim().split("\\s+");

        Set<BigInteger> reachable = new HashSet<>();
        reachable.add(BigInteger.ZERO);

        Set<BigInteger> current = new HashSet<>();
        current.add(BigInteger.ZERO);

        for (int press = 1; press <= MAX_PRESSES; press++) {

            Set<BigInteger> next = new HashSet<>();

            for (BigInteger num : current) {
                for (String button : buttons) {
                    next.add(apply(num, button));
                }
            }

            reachable.addAll(next);
            current = next;
        }

        BigInteger sum = BigInteger.ZERO;

        for (BigInteger num : reachable) {
            sum = sum.add(num);
        }

        System.out.println("Sum: " + sum);
    }
}
