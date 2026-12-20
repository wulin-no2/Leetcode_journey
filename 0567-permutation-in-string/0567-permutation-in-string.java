class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if(s2.length() < s1.length()) return false;
        // encode s1 
        // use sliding window to compare sustring in s2
        int len = s1.length();
        int[] arr1 = new int[26];
        int[] arr2 = new int[26];
        // calculate how many matches they have at first
        for(int i = 0; i < len ; i++){
            arr1[s1.charAt(i) - 'a']++;
            arr2[s2.charAt(i) - 'a']++;
        }
        if(Arrays.equals(arr1, arr2)) return true;
        for(int right = len; right < s2.length() ; right++){
            int left = right - len;
            arr2[s2.charAt(right) - 'a']++;
            arr2[s2.charAt(left) - 'a']--;
            if(Arrays.equals(arr1, arr2)) return true;
        }
        return false;
        
        
    }

}