
package Day07;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

public class LavaFlows2 {

    private static final double EPS = 1e-10;

    static class Instruction {
        String type;
        String name;
        String first;
        String second;
        int x;
        int y;

        Instruction(String type, String name, String first, String second, int x, int y) {
            this.type = type;
            this.name = name;
            this.first = first;
            this.second = second;
            this.x = x;
            this.y = y;
        }
    }

    public static void main(String[] args) throws IOException {
        List<Instruction> instructions = new ArrayList<>();
        Map<String, Integer> indices = new LinkedHashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader("Day7/input.txt"))) {
            String line;

            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }

                StringTokenizer st = new StringTokenizer(line);

                String name = st.nextToken();
                st.nextToken();

                String third = st.nextToken();

                Instruction instruction;

                if (third.equals("at")) {
                    int[] point = parsePair(st.nextToken());

                    instruction = new Instruction(
                            "at", name, null, null, point[0], point[1]
                    );

                } else if (third.equals("between")) {
                    String first = st.nextToken();
                    st.nextToken();
                    String second = st.nextToken();

                    instruction = new Instruction(
                            "between", name, first, second, 0, 0
                    );

                    addName(indices, first);
                    addName(indices, second);

                } else {
                    int[] delta = parsePair(third);

                    st.nextToken();
                    String reference = st.nextToken();

                    instruction = new Instruction(
                            "relative", name, reference, null,
                            delta[0], delta[1]
                    );

                    addName(indices, reference);
                }

                instructions.add(instruction);
                addName(indices, name);
            }
        }

        int variables = indices.size();
        int equations = instructions.size();

        double[][] matrix = new double[equations][variables + 2];

        for (int i = 0; i < equations; i++) {
            Instruction instruction = instructions.get(i);

            int nameIndex = indices.get(instruction.name);

            if (instruction.type.equals("at")) {
                matrix[i][nameIndex] = 1;
                matrix[i][variables] = instruction.x;
                matrix[i][variables + 1] = instruction.y;

            } else if (instruction.type.equals("relative")) {
                int referenceIndex = indices.get(instruction.first);

                matrix[i][nameIndex] += 1;
                matrix[i][referenceIndex] -= 1;

                matrix[i][variables] = instruction.x;
                matrix[i][variables + 1] = instruction.y;

            } else {
                int firstIndex = indices.get(instruction.first);
                int secondIndex = indices.get(instruction.second);

                matrix[i][nameIndex] += 1;
                matrix[i][firstIndex] -= 0.5;
                matrix[i][secondIndex] -= 0.5;
            }
        }

        int[] pivotRows = new int[variables];
        Arrays.fill(pivotRows, -1);

        int pivotRow = 0;

        for (int col = 0; col < variables && pivotRow < equations; col++) {

            int bestRow = pivotRow;

            for (int r = pivotRow + 1; r < equations; r++) {
                if (Math.abs(matrix[r][col]) > Math.abs(matrix[bestRow][col])) {
                    bestRow = r;
                }
            }

            if (Math.abs(matrix[bestRow][col]) < EPS) {
                continue;
            }

            double[] temp = matrix[pivotRow];
            matrix[pivotRow] = matrix[bestRow];
            matrix[bestRow] = temp;

            double pivot = matrix[pivotRow][col];

            for (int j = col; j < variables + 2; j++) {
                matrix[pivotRow][j] /= pivot;
            }

            for (int r = 0; r < equations; r++) {
                if (r == pivotRow) {
                    continue;
                }

                double factor = matrix[r][col];

                if (Math.abs(factor) < EPS) {
                    continue;
                }

                for (int j = col; j < variables + 2; j++) {
                    matrix[r][j] -= factor * matrix[pivotRow][j];
                }

                matrix[r][col] = 0;
            }

            pivotRows[col] = pivotRow;
            pivotRow++;
        }

        // Check for inconsistent equations.
        for (int r = pivotRow; r < equations; r++) {
            double maxCoefficient = 0;

            for (int c = 0; c < variables; c++) {
                maxCoefficient = Math.max(
                        maxCoefficient, Math.abs(matrix[r][c])
                );
            }

            if (maxCoefficient < 1e-8 &&
                    (Math.abs(matrix[r][variables]) > 1e-6 ||
                     Math.abs(matrix[r][variables + 1]) > 1e-6)) {
                throw new IllegalStateException("The equations are inconsistent.");
            }
        }

        Integer xIndex = indices.get("X");

        if (xIndex == null || pivotRows[xIndex] == -1) {
            throw new IllegalStateException("X is not uniquely determined.");
        }

        int xRow = pivotRows[xIndex];

        // X must not depend on any free variable.
        for (int col = 0; col < variables; col++) {
            if (pivotRows[col] == -1 &&
                    Math.abs(matrix[xRow][col]) > 1e-8) {
                throw new IllegalStateException("X is not uniquely determined.");
            }
        }

        double x = matrix[xRow][variables];
        double y = matrix[xRow][variables + 1];

        System.out.println("X = " + Math.round(x) + "," + Math.round(y));
    }

    private static void addName(Map<String, Integer> indices, String name) {
        if (!indices.containsKey(name)) {
            indices.put(name, indices.size());
        }
    }

    private static int[] parsePair(String value) {
        int comma = value.indexOf(',');

        int x = Integer.parseInt(value.substring(0, comma));
        int y = Integer.parseInt(value.substring(comma + 1));

        return new int[]{x, y};
    }
}
