class Solution {
    public int characterReplacement(String s, int k) {
        // sliding window
        int res = 0;
        int left = 0;
        // use hashing to track the most frequent character
        int[] count = new int[26];
        int maxFrequency = 0;
        for(int right = 0; right < s.length(); right++){
            // right - left + 1 = length of the substring
            // right - left + 1 - maxFrequency <= k;
            // if not meet, move left until meet, then update maxFrequency and res;
            // if meet, then update maxFrequency and res;

            // check if meet;
            // update maxFrequency:
            count[s.charAt(right) - 'A']++;
            maxFrequency = Math.max(maxFrequency, count[s.charAt(right) - 'A']);
            if(right - left + 1 - maxFrequency <= k){
                res = Math.max(res, right - left + 1);
            } else{
                while(right - left + 1 - maxFrequency > k){
                    count[s.charAt(left) - 'A']--;
                    left++;
                }
            }
        }
        return res;
    }
}