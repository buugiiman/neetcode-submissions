class Solution {
    public int trap(int[] height) {
        
        int low = 0;
        int high = height.length-1;

        int lmax = height[low];
        int rmax = height[high];

        int ans = 0;

        while (low < high) {
            lmax = Math.max(lmax, height[low]);
            rmax = Math.max(rmax, height[high]);

            if (lmax <= rmax) {
                ans += (lmax - height[low]);
                low++;
            } else {
                ans += (rmax - height[high]);
                high--;
            }
        }

        return ans;
    }
}
