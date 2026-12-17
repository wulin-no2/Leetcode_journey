class Solution {
    public int search(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;
        while(left <= right){
            int mid = (left + right) / 2;
            if(nums[mid] >= nums[left]){ // left part in order
                if(target == nums[mid]) return mid;
                else if(target < nums[mid] && target >= nums[left]) right = mid - 1;
                else left = mid + 1;
            } else{ // right part in order
                if(target == nums[mid]) return mid;
                else if(target > nums[mid] && target <= nums[right]) left = mid + 1;
                else right = mid - 1;
            }
        }
        // return index
        return -1;
    }
}