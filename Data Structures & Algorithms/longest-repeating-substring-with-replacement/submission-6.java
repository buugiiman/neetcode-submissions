class Solution {
    public int characterReplacement(String s, int k) {
        
        int[] count = new int[26];

        for(int i = 0; i < s.length(); i++) {
            count[s.charAt(i) - 'A']++;
        }

        int left = 0;
        int[] freqCount = new int[26];

        int maxFreq = 0;
        int ans = 0;

        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);
            freqCount[ch - 'A']++;
            maxFreq = Math.max(maxFreq, freqCount[ch-'A']);

            if ((right - left + 1) - maxFreq > k) {
                char leftchar = s.charAt(left);
                freqCount[leftchar-'A']--;
                left++;
            }

            ans = Math.max(ans, (right - left + 1));
        }

        return ans;
    }
}
