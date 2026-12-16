class Solution {
    public int[] twoSum(int[] nums, int target) {
        // we want to remember index and number, use map
        Map<Integer, Integer> map = new HashMap<>();
        for(int i = 0 ; i < nums.length; i ++){
            // check if target - nums[i] is a key in the map
            if(map.containsKey(target - nums[i])){
                return new int[]{i, map.get(target - nums[i])};
            }
            map.put(nums[i], i);
        }
        return null;
    }
}