class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> path = new ArrayList<>();
        Set<Integer> set = new HashSet<>();  // set to record used
        backtracking(nums, set, res, path);
        return res;
    }
    public void backtracking(int[] nums, Set<Integer> set, List<List<Integer>> res, List<Integer>path){
        if(path.size() == nums.length) {
            res.add(new ArrayList<>(path));
            return;
        }
        for(int i = 0 ; i < nums.length ; i++){
            int ele = nums[i];
            if(set.contains(ele)) continue;
            path.add(ele);
            set.add(ele);
            backtracking(nums, set, res, path);
            path.remove(path.size() - 1);
            set.remove(ele);
        }
    }
}