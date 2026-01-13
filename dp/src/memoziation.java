import java.util.Arrays;

public class memoziation {
    static int fib(int n, int[] dp) {
        if (n <= 1) return n;       // base cases

        if (dp[n] != -1) return dp[n];  // already calculated

        // store and return result
        return dp[n] = fib(n - 1, dp) + fib(n - 2, dp);
    }

    public static void main(String[] args) {
        int n=10;
        int[]dp=new int[n+1];
        Arrays.fill(dp,-1);
        System.out.println(fib(n,dp));
    }
}
