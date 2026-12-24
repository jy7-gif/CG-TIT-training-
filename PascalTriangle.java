public class PascalTriangle {
    public static void main(String[] args) {
        int rows = 5;
        int[][] triangle = new int[rows][];

        for (int r = 0; r < rows; r++) {
            triangle[r] = new int[r + 1];
            triangle[r][0] = 1;
            triangle[r][r] = 1;

            for (int c = 1; c < r; c++) {
                triangle[r][c] = triangle[r - 1][c - 1] + triangle[r - 1][c];
            }

            System.out.print(" ".repeat(rows - r - 1));
            for (int c = 0; c <= r; c++) {
                System.out.print(triangle[r][c] + (c < r ? " " : ""));
            }
            System.out.println();
        }
    }
}