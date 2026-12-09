package assignment_1_DP;

import java.util.HashSet;
import java.util.Set;

public class DeliveryDroneRoutes {
    private static final long MOD = 1_000_000_007L;

    public static long countRoutes(int n, int[] noFlyCheckpoints) {
        Set<Integer> noFly = new HashSet<>();
        for (int cp : noFlyCheckpoints) {
            noFly.add(cp);
        }

        if (noFly.contains(n)) {
            return 0;
        }

        long[] dp = new long[n + 1];
        dp[0] = 1;

        for (int i = 1; i <= n; i++) {
            if (noFly.contains(i)) {
                dp[i] = 0;
                continue;
            }
            long routes = dp[i - 1];
            if (i >= 2) {
                routes = (routes + dp[i - 2]) % MOD;
            }
            if (i >= 3) {
                routes = (routes + dp[i - 3]) % MOD;
            }
            dp[i] = routes;
        }

        return dp[n];
    }

    public static void main(String[] args) {
        int n = 6;
        int[] noFly = {2, 5};
        System.out.println(countRoutes(n, noFly));
    }
}