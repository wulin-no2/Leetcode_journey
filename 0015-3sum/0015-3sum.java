class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        // sort it
        Arrays.sort(nums);
        // two pointers
        for(int i = 0; i < nums.length - 2; i++){
            int num1 = nums[i];
            if(num1 > 0) break;
            if(i > 0 && nums[i] == nums[i - 1]) continue; // remove duplicate
            int left = i + 1;
            int right = nums.length - 1;
            while(left < right){
                if(nums[left] + nums[right] + num1 == 0) {
                    res.add(Arrays.asList(nums[i], nums[left], nums[right]));
                    while(left < right && nums[left + 1] == nums[left])left++; // remove duplicate
                    while(left < right && nums[right - 1] == nums[right])right--; // remove duplicate
                    left++;
                    right--;
                }
                else if(nums[left] + nums[right] + num1 > 0) right--;
                else left++;
            }
        }
        return res;
        
    }
}