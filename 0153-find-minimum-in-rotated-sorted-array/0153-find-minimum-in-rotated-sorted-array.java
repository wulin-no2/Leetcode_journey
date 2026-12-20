class Solution {
    public int findMin(int[] nums) {
        // FFFFT, trim left
        // binary search
        int left = 0;
        int right = nums.length - 1;
        while(left < right){
            int mid = (left + right) / 2;
            if(nums[mid] <= nums[right]){ 
                right = mid; 
            } else{
                left = mid + 1;
            }
        }
        return nums[left];
        
    }
}