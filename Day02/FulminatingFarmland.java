
package Day02;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FulminatingFarmland {

    public static final String pattern = "roygbv";

    public static void main(String args[]) throws IOException {
        String program = Files.readString(Path.of("Day2/input.txt")).trim();

        int distance = 0, n = program.length(), m = pattern.length();
        int programIdx = 0;
        int prevIdx = 0;
        int i = 1;

        while (programIdx < n) {

            if (pattern.charAt(i % m) == program.charAt(programIdx)) {
                distance += i - prevIdx;
                prevIdx = i;
                programIdx++;
            }

            i++;
        }

        System.out.println("Distance = " + distance);
    }
}
