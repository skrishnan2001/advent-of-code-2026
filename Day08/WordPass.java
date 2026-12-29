package Day08;

import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class WordPass {

    public static void main(String[] args) throws Exception {
        List<String> lines = Files.readAllLines(Path.of("Day8/input.txt"));

        String seed = lines.get(0).substring(
            lines.get(0).indexOf(':') + 1
        ).trim();

        List<Integer> numbers = new ArrayList<>();

        Pattern pattern = Pattern.compile("\\d+");

        for (int i = 1; i < lines.size(); i++) {
            Matcher matcher = pattern.matcher(lines.get(i));

            while (matcher.find()) {
                numbers.add(Integer.parseInt(matcher.group()));
            }
        }

        int passwordStart = numbers.get(0);
        int passwordLength = numbers.get(1);

        StringBuilder sb = new StringBuilder(seed);

        int step = 1;
        int targetLength = passwordStart + passwordLength - 1;

        while (sb.length() < targetLength) {

            int start = step - 1;
            int end = 2 * step - 2;

            for (int i = end; i >= start; i--) {
                sb.append(sb.charAt(i));
            }

            step++;
        }

        String password = sb.substring(
            passwordStart - 1,
            passwordStart - 1 + passwordLength
        );

        System.out.println(password);
    }
}
