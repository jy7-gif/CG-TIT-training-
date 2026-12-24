public class SaddlePoint {
    public static void main(String[] args) {
        int[][] grid = {{3, 7, 8}, {9, 11, 13}, {15, 16, 17}};
        boolean found = false;

        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                int value = grid[r][c];
                boolean isSaddle = true;

                for (int k = 0; k < 3; k++) {
                    // strictly lowest in its row
                    if (k != c && grid[r][k] <= value) isSaddle = false;
                    // strictly highest in its column
                    if (k != r && grid[k][c] >= value) isSaddle = false;
                }

                if (isSaddle) {
                    System.out.println("Saddle Point: " + value
                            + " at (Row " + (r + 1) + ", Col " + (c + 1) + ")");
                    found = true;
                }
            }
        }

        if (!found) System.out.println("No saddle point found");
    }
}