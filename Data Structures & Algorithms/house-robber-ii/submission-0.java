class Solution {
    public int rob(int[] nums) {

        if (nums.length == 1) {
            return nums[0];
        }

        if (nums.length == 2){
            return Math.max(nums[0], nums[1]);
        }

        int DP1[] = new int[nums.length-1];
        int DP2[] = new int[nums.length-1];

        DP1[0] = nums[0];

        DP2[0] = nums[1];
        
        for (int i = 1; i < nums.length-1; i++) {
            if (i == 1) {
                DP1[i] = Math.max(nums[i], DP1[i-1]);
            } else {
                DP1[i] = Math.max(nums[i] + DP1[i-2], DP1[i-1]);
            }
        }

        for (int i = 2; i < nums.length; i++) {
            if (i == 2) {
                DP2[i-1] = Math.max(nums[i], DP2[0]);
            } else {
                DP2[i-1] = Math.max(nums[i] + DP2[i-3], DP2[i-2]);
            }
        }

        return Math.max(DP2[nums.length-2], DP1[nums.length-2]);
    }
}
