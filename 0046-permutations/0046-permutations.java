class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> path = new ArrayList<>();
        // use a set to track what we used
        Set<Integer> set = new HashSet<>();
        backtracking(nums, res, path, set);
        return res;
    }
    public void backtracking(int[] nums, List<List<Integer>> res, List<Integer> path, Set<Integer> set){
        if(path.size() == nums.length) {
            res.add(new ArrayList<>(path));
            return;
        }
        for(int i = 0; i < nums.length; i++){
            if(set.contains(nums[i])) continue;
            path.add(nums[i]);
            set.add(nums[i]);
            backtracking(nums, res, path, set);
            path.remove(path.size() - 1);
            set.remove(nums[i]);
        }
    }
}