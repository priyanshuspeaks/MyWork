package DSA.Kunal_DSA.Backtracking.Maze;

import java.util.Arrays;

public class C4_mazeAllPathWithMatrix {

    // Print path as well as matrix required to reach that path
    static void pathWithMatrix(String p, int r, int c, boolean[][] matrixCell, int[][] matrix, int value) {
        if (r == matrixCell.length - 1 && c == matrixCell[0].length - 1) {
            matrix[r][c] = value;
            System.out.println(p);
            for (int[] arr : matrix) {
                System.out.println(Arrays.toString(arr));
            }
            System.out.println();
            matrix[r][c] = 0; // backtrack step
            return;
        }

        if (!matrixCell[r][c]) return;

        matrixCell[r][c] = false;
        matrix[r][c] = value;

        if (r < matrixCell.length - 1) pathWithMatrix(p + "D", r + 1, c, matrixCell, matrix, value + 1);
        if (c < matrixCell[0].length - 1) pathWithMatrix(p + "R", r, c + 1, matrixCell, matrix, value + 1);
        if (r > 0) pathWithMatrix(p + "U", r - 1, c, matrixCell, matrix, value + 1);
        if (c > 0) pathWithMatrix(p + "L", r, c - 1, matrixCell, matrix, value + 1);

        matrixCell[r][c] = true;
        matrix[r][c] = 0; // backtrack step
    }
    public static void main(String[] args) {
        boolean[][] matrixCell = {
            {true, true, true},
            {true, true, true},
            {true, true, true}
        };

        int[][] matrix = new int[matrixCell.length][matrixCell[0].length];

        pathWithMatrix("", 0, 0, matrixCell, matrix, 1);
    }
}

