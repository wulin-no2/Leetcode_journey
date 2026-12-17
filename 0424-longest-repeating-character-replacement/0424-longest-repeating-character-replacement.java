class Solution {
    public int characterReplacement(String s, int k) {
        int res = 0;
        int left = 0;
        int maxFrequency = 0;
        int[] count = new int[26]; // added
        for(int right = 0; right < s.length() ; right++){
            int index = s.charAt(right) - 'A'; // added
            count[index]++; // added
            maxFrequency = Math.max(maxFrequency, count[index]); // added
            while(right - left + 1 - maxFrequency > k){
                count[s.charAt(left) - 'A']--; // added
                left++;
            }
            // maxFrequency = right - left + 1 - k; 
            res = Math.max(res, right - left + 1);
        }
        return res;
    }
}