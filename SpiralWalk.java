import java.util.ArrayList;
import java.util.List;

public class SpiralWalk {
    public static void main(String[] args) {
        int[][] grid = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        int top = 0, bottom = grid.length - 1;  //  0 and 2
        int left = 0, right = grid[0].length - 1;  // 0 and 2
        List<Integer> result = new ArrayList<>();

        while (top <= bottom && left <= right) {
            // Top row: left to right

            for (int c = left; c <= right; c++) {   // top+++
                result.add(grid[top][c]);
            }
            top++;

            // Right column: top to bottom
            for (int r = top; r <= bottom; r++) {  // right--
                result.add(grid[r][right]);
            }
            right--;

            // Bottom row: right to left
            if (top <= bottom) {
                for (int c = right; c >= left; c--) {   // bottom--
                    result.add(grid[bottom][c]);
                }
                bottom--;
            }

            // Left column: bottom to top
            if (left <= right) {
                for (int r = bottom; r >= top; r--) {  //left++
                    result.add(grid[r][left]);
                }
                left++;
            }
        }

        System.out.println("Spiral Order: " + result);
    }
}