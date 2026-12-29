package Day05;

import java.math.BigInteger;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class RhythmicFactory2 {
    static final BigInteger MAX_VALUE = BigInteger.valueOf(9999);

    static BigInteger apply(BigInteger num, String button) {

        BigInteger result;

        if (button.startsWith("[*")) {
            BigInteger multiplier = new BigInteger(
                button.substring(2, button.length() - 1)
            );
            result = num.multiply(multiplier);
        }

        else if (button.startsWith("[/")) {
            BigInteger divisor = new BigInteger(
                button.substring(2, button.length() - 1)
            );
            result = num.divide(divisor);
        }

        else if (button.equals("[oct]")) {
            result = new BigInteger(num.toString(8));
        }

        else if (button.equals("[bksp]")) {
            result = num.divide(BigInteger.TEN);
        }

        else if (button.contains("->")) {
            String[] parts = button.substring(
                1, button.length() - 1
            ).split("->");

            char from = parts[0].charAt(0);
            char to = parts[1].charAt(0);

            result = new BigInteger(num.toString().replace(from, to));
        }

        else {
            String digit = button.substring(
                        1, button.length() - 1
                    );

        if (num.equals(BigInteger.ZERO)) {
            result = new BigInteger(digit);
        }

        else {
            result = new BigInteger(num.toString() + digit);
        }
        }

        return result.compareTo(MAX_VALUE) > 0 ? num : result;
    }

    public static void main(String[] args) throws Exception {

        String input = Files.readString(
            Path.of("Day5/input.txt")
        );

        String[] buttons = input.trim().split("\\s+");

        Set<BigInteger> visited = new HashSet<>();
        Queue<BigInteger> q = new LinkedList<>();

        BigInteger sum = BigInteger.ZERO;

        visited.add(sum);
        q.add(sum);

        while(!q.isEmpty()) {
            BigInteger current = q.poll();

            for(String button : buttons) {
                BigInteger next = apply(current, button);

                if(!visited.contains(next)) {
                    visited.add(next);
                    q.add(next);
                }
            }
        }

        for (BigInteger num : visited) {
            sum = sum.add(num);
        }

        System.out.println("Sum: " + sum);
    }
}
