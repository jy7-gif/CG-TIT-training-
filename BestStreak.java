public class BestStreak {
    public static void main(String[] args) {
        int[] profits = {-2, 1, -3, 4, -1, 2, 1, -5};

        int current = profits[0];  // streak ending on the current day
        int best = profits[0];     // highest streak seen so far

        for (int i = 1; i < profits.length; i++) {
            current = Math.max(profits[i], current + profits[i]);  // restart or extend
            best = Math.max(best, current);                        // save the peak
        }

        System.out.println("Best Unbroken Streak Total: " + best);
    }
}