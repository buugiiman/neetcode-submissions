class Solution {
    public int largestRectangleArea(int[] heights) {
        int res = 0;
        Stack<Integer> st = new Stack<>();

        for (int i = 0; i < heights.length; i++) {
            while(!st.isEmpty() && heights[st.peek()] >= heights[i]) {
                int height = heights[st.pop()];
                int width = st.isEmpty() ? i : i - st.peek() - 1;

                res = Math.max(res, height * width);
            }
            st.push(i);
        }

        int n = heights.length;

        while (!st.isEmpty()) {
            int height = heights[st.pop()];
            int width = st.isEmpty() ? n : n - st.peek() - 1;
            res = Math.max(res, height * width);
        }

        return res;
    }
}
