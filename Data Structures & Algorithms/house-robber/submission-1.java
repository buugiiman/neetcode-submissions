class Solution {
    public int rob(int[] nums) {

        if (nums.length == 1) {
            return nums[0];
        }

        //DP[i] represents the maximum money after i-th house

        int[] DP = new int[nums.length];
        DP[0] = nums[0];
        DP[1] = Math.max(nums[0], nums[1]);

        //DP[i] = max(nums[i] + DP[i-2], DP[i-1])

        for (int i = 2; i < nums.length; i++) {
            DP[i] = Math.max(nums[i] + DP[i-2], DP[i-1]);
        }

        return DP[nums.length-1];
    }
}
