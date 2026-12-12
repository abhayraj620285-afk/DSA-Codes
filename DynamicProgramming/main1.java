package DynamicProgramming;

public class main1 {
    public static int helper(int a , int b){
        if (a >= b) return a - b;
        int mul = 1 + helper(a * 2, b);
        int sub = Integer.MAX_VALUE;
        if (a > 2) {
            // subtract once, then double (2 clicks) -> a becomes 2*(a-1)
            sub = 2 + helper(2 * (a - 1), b);
        }

        return Math.min(mul, sub);
    }

    static void main() {
        System.out.println(helper(4,6));
    }
}
