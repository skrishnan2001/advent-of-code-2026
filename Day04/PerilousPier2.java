package Day04;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class PerilousPier2 {

    private static int minInstructions(String s) {
        int n = s.length();

        for (int k = 1; k <= n; k++) {
            int[] pattern = new int[k];
            boolean valid = true;

            for (int i = 0; i < n; i++) {
                char c = s.charAt(i);

                if (c == '?') {
                    continue;
                }

                int idx = i % k;
                int color = c;

                if (pattern[idx] != 0 && pattern[idx] != color) {
                    valid = false;
                    break;
                }

                pattern[idx] = color;
            }

            if (valid) {
                return k;
            }
        }

        return n;
    }

    public static void main(String[] args) throws IOException {
        StringBuilder barcode = new StringBuilder();

        try (BufferedReader br = new BufferedReader(
                new FileReader("Day4/input.txt"))) {

            String line;

            while ((line = br.readLine()) != null) {
                barcode.append(line.trim());
            }
        }

        System.out.println(minInstructions(barcode.toString()));
    }
}
