public class Exactchange {
    public static void main(String[] args) {

        int ch = 2000 - 637;
        int r = ch;
        int[] denominations = {500, 200, 100, 50, 20, 10, 5, 2, 1};
        StringBuilder result = new StringBuilder();
        

        for (int d : denominations) {
            int c = r/ d;   
            r = r % d;   

            if (c > 0) {
                if (result.length() > 0) {
                    result.append(" | ");
                }
                result.append(d).append("x").append(c);
            }
        }

        System.out.println("change : Rs " + ch);
        System.out.println(result);
    }
}