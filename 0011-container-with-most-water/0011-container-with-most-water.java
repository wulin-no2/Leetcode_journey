class Solution {
    public int maxArea(int[] height) {
        // two pointers
        int len = height.length;
        int left = 0;
        int right = len - 1;
        int res = 0;
        while(left < right){
            int area = (right - left) * Math.min(height[left], height[right]);
            res = Math.max(res, area);
            // we move the short one to a longer one
            if (height[left] <= height[right]) {
                left++;
            } else {
                right--;
            }
        }
        return res;
    }
}