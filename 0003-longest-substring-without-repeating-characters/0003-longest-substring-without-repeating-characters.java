class Solution {
    public int lengthOfLongestSubstring(String s) {
        // use sliding window
        // 2 pointers, one left, one right
        // move p2, if there's repeating char, move left until no repeating
        // keep track of the length;
        int res = 0;
        int left = 0;
        // use set to track the character
        Set<Character> set = new HashSet<>();

        for(int right = 0 ; right < s.length() ; right++){
            char c = s.charAt(right);
            while(set.contains(c) && left < right){
                set.remove(s.charAt(left));
                left++;
            }
            set.add(c);
            res = Math.max(res, set.size());
        }
        return res;
    }
}