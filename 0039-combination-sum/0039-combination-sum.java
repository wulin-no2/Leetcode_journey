class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        // for the same layer, we can choose the same element as last layer, but not the element before last layer, startIndex, target
         List<List<Integer>> res = new ArrayList<>();
         List<Integer> path = new ArrayList<>();
         backtracking(candidates, target, res, path, 0);
         return res;
    }
    public void backtracking(int[] candidates, int target, List<List<Integer>> res, List<Integer> path, int startIndex){
        if(target == 0) res.add(new ArrayList<>(path));
        if(target < 0) return;
        for(int i = startIndex; i < candidates.length; i ++){
            path.add(candidates[i]);
            target = target - candidates[i];
            backtracking(candidates, target, res, path, i);
            path.remove(path.size() - 1);
            target = target + candidates[i];
        }
    }
}