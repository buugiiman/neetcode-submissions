class Solution {
    public String minWindow(String s, String t) {
        
        int count[] = new int[128];
        int windowCount[] = new int[128];

        int need = 0;
        int have = 0;

        for (char c : t.toCharArray()) {
            if (count[c] == 0) {
                need++;
            }
            count[c]++;
        }

        int left = 0;
        int start = 0;
        int minLen = Integer.MAX_VALUE;

        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);
            windowCount[ch]++;

            if (count[ch] == windowCount[ch]) {
                have++;
            }

            while (need == have) {
                int len = right - left + 1;
                if (minLen > len) {
                    minLen = len;
                    start = left;
                }

                char leftCh = s.charAt(left);
                windowCount[leftCh]--;

                if (windowCount[leftCh] < count[leftCh]) {
                    have--;
                }

                left++;
            }
        }

        if (minLen == Integer.MAX_VALUE) {
            return new String();
        }

        return s.substring(start, start + minLen);
    }
    
}
