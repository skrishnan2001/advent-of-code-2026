package Day04;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class PerilousPier {

    private static int minInstructions(String s) {
        int n = s.length();

        for (int k = 1; k <= n; k++) {
            boolean valid = true;
            char[] pattern = new char[k];

            for (int i = 0; i < n; i++) {
                char c = s.charAt(i);

                if (c == '?') {
                    continue;
                }

                int idx = i % k;

                if (pattern[idx] != '\0' && pattern[idx] != c) {
                    valid = false;
                    break;
                }

                pattern[idx] = c;
            }

            if (valid) {
                return k;
            }
        }

        return n;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(
            new FileReader("Day4/input.txt")
        );

        String line;
        int total = 0;

        while ((line = br.readLine()) != null) {
            line = line.trim();

            if (line.isEmpty()) {
                continue;
            }

            total += minInstructions(line);
        }

        br.close();

        System.out.println(total);
    }
}
