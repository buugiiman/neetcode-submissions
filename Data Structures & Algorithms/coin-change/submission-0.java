class Solution {
    public int coinChange(int[] coins, int amount) {

        int max = amount+1;

        int[] DP = new int[amount+1];
        Arrays.fill(DP, max);

        DP[0] = 0;

        for (int x = 1; x <= amount; x++) {
            for (int coin : coins) {
                if (x - coin >= 0) {
                    DP[x] = Math.min(DP[x], 1 + DP[x-coin]);
                }
            }
        }

        return DP[amount] < max ? DP[amount] : -1;
    }
}
