public class ExactChangeBreakdown {
    public static void main(String[] args) {
        int ch = 2000 - 637;
        System.out.println("Change Owed: Rs " + ch);
        boolean first = true;

        for (int x : new int[]{500, 200, 100, 50, 20, 10, 5, 2, 1}) {
            int c = ch / x;
            if (c > 0) {
                System.out.print((!first ? " | " : "") + x + "x" + c);
                first = false;
                ch %= x;
            }
        }

        System.out.println();
    }
}