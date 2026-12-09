class Solution {
    public String minWindow(String s, String t) {
        int count[] = new int[128];
        int windowCount[] = new int[128];

        int need = 0;
        int have = 0;

        for (int i = 0; i < t.length(); i++) {
            if (count[t.charAt(i)] == 0) {
                need++;
            }

            count[t.charAt(i)]++;
        }

        int start = 0;
        int left = 0;
        int minLen = Integer.MAX_VALUE;

        for(int right = 0; right < s.length(); right++) {
            int index = s.charAt(right);
            windowCount[index]++;

            if (count[index] == windowCount[index]) {
                have++;
            }

            while (need == have) {
                int len = right - left + 1;
                if (minLen > len) {
                    minLen = len;
                    start = left;
                }

                int leftIndex = s.charAt(left);
                windowCount[leftIndex]--;

                if (windowCount[leftIndex] < count[leftIndex]) {
                    have--;
                }

                left++;
            }
        }

        return minLen == Integer.MAX_VALUE ? new String() : s.substring(start, start + minLen);

    }
}
