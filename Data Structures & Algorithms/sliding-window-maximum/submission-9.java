class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {

        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a, b) -> Integer.compare(b[1], a[1]));
        int[] res = new int[nums.length-k+1];

        int left = 0;
        
        while(left < k) {
            maxHeap.offer(new int[]{left, nums[left]});
            left++;
        }

        left = 0;
        res[left++] = maxHeap.peek()[1];

        for (int right = k; right < nums.length; right++) {
            while(!maxHeap.isEmpty() && maxHeap.peek()[0] < left) {
                maxHeap.poll();
            }

            maxHeap.offer(new int[]{right, nums[right]});
            res[left] = maxHeap.peek()[1];

            left++;
        }

        return res;
    }
}
