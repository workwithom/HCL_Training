package assignment_1_DP;

import java.util.HashSet;
import java.util.Set;

public class EmergencyEvacuation {
    private static final long MOD = 1_000_000_007L;

    public static long countWays(int n, int[] blockedFloors) {
        Set<Integer> blocked = new HashSet<>();
        for (int floor : blockedFloors) {
            blocked.add(floor);
        }

        if (blocked.contains(n)) {
            return 0;
        }

        long[] dp = new long[n + 1];
        dp[0] = 1;

        for (int i = 1; i <= n; i++) {
            if (blocked.contains(i)) {
                dp[i] = 0;
                continue;
            }
            long ways = dp[i - 1];
            if (i >= 2) {
                ways = (ways + dp[i - 2]) % MOD;
            }
            dp[i] = ways;
        }

        return dp[n];
    }

    public static void main(String[] args) {
        int n = 6;
        int[] blocked = {2, 4};
        System.out.println(countWays(n, blocked));
    }
}
