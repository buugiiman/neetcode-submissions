class Solution {
    public String minWindow(String s, String t) {
        int need = 0;
        int have = 0;

        int count[] = new int[128];
        int[] windowCount = new int[128];

        for (char c : t.toCharArray()) {
            if(count[c] == 0) {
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

            if (windowCount[ch] == count[ch]) {
                have++;
            }

            while(need == have) {
                int length = right - left + 1;
                if (minLen > length) {
                    minLen = length;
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

        return s.substring(start, start+minLen);
    }
}
