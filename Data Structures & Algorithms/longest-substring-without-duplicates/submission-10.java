class Solution {
    public int lengthOfLongestSubstring(String s) {
        
        Set<Character> set = new HashSet<>();
        int left = 0;

        int len = 0;

        for (int right = 0; right < s.length(); right++) {
            while(set.contains(s.charAt(right))) {
                len = Math.max(len, right-left);
                set.remove(s.charAt(left++));
            }
            set.add(s.charAt(right));
        }

        return set.size() > len ? set.size() : len;
    }
}
