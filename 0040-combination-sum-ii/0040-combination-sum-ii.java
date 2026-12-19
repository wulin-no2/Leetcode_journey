class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> path = new ArrayList<>();
        backtracking(candidates, target, res, path, 0);
        return res;
    }
    public void backtracking(int[] candidates, int target, List<List<Integer>> res, List<Integer> path, int startIndex){
        if(target == 0) {
            res.add(new ArrayList<>(path));
            return;
        }
        if(target < 0) return;
        for(int i = startIndex; i < candidates.length; i++){
            if(i != startIndex && candidates[i] == candidates[i - 1]) continue;
            if(candidates[i] > target) break;
            path.add(candidates[i]);
            target = target - candidates[i];
            backtracking(candidates, target, res, path, i + 1);
            path.remove(path.size() - 1);
            target = target + candidates[i];
        }

    }
}