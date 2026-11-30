class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        
        int[][] pairs = new int[position.length][2];

        for (int i = 0; i < position.length; i++) {
            pairs[i][0] = speed[i];
            pairs[i][1] = position[i];
        }

        Arrays.sort(pairs, (a, b) -> Integer.compare(b[1], a[1]));

        Stack<Double> st = new Stack<>();
        
        for (int i = 0; i < position.length; i++) {
            double time = (double) (target - pairs[i][1]) / pairs[i][0];

            if (!st.isEmpty() && st.peek() >= time) {
                continue;
            } else {
                st.push(time);
            }
        }

        return st.size();
    }
}
