class Solution {
    public int[][] merge(int[][] intervals) {
        // sort it based on first ele, then compare curr[1] vs next[0],
        // if curr[1] >= next[0] , merge , update curr[1]
        // else put in res and curr = next;
        List<int[]> list = new ArrayList<>();
        Arrays.sort(intervals, (a,b)->Integer.compare(a[0], b[0]));
        int[] curr = intervals[0];
        for(int i = 0 ; i < intervals.length - 1; i++){
            int[] next = intervals[i + 1];
            if(curr[1] >= next[0]){ // merge
                curr[1] = Math.max(curr[1], next[1]);
            }else{ // put in list
                list.add(curr);
                curr = next;
            }
        }
        list.add(curr);
        return list.toArray(new int[list.size()][2]);
        
    }
}