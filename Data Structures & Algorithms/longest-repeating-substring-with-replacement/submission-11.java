class Solution {
    public int characterReplacement(String s, int k) {

        int[] count = new int[26];

        int left = 0;
        int maxFreq = 0;

        int len = 0;

        for (int right = 0; right < s.length(); right++) {
            int index = s.charAt(right) - 'A';
            count[index]++;
            maxFreq = Math.max(maxFreq, count[index]);

            if ((right - left + 1) - maxFreq > k) {
                int leftIndex = s.charAt(left) - 'A';
                count[leftIndex]--;
                left++;
            }

            len = Math.max(len, right - left + 1);
        }

        return len;
    }
}
