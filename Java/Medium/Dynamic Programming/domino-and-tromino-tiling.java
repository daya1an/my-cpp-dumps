class Solution {
    public int numTilings(int n) {

        int MOD = 1_000_000_007;
        int[] ways = new int[n + 1];

        ways[0] = 1;
        if (n >= 1) ways[1] = 1;
        if (n >= 2) ways[2] = 2;

        for (int i = 3; i <= n; i++) {
            ways[i] = (int) ((2L * ways[i-1] + ways[i-3]) % MOD);
        }

        return ways[n];
    }
}
