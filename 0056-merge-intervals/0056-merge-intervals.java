class Solution {
    public int[][] merge(int[][] intervals) {
        if (intervals.length == 0) return new int[0][2];
        // sort it base on interval[0], go through array from beginning
        // compare the end of prev vs the start of the next
        // if intervalNext[0] <= internalPrev[1], merge them, update the end of the interval and compare with next
        List<int[]> list = new ArrayList<>();
        Arrays.sort(intervals, (a,b)->Integer.compare(a[0],b[0]));
        int[] current = intervals[0];  // should be out of loop
        for(int i = 0; i < intervals.length - 1; i++){
            int[] next = intervals[i + 1];
            if(next[0] <= current[1]){
                // merge
                current[0] = current[0];
                current[1] = Math.max(current[1], next[1]);
            } else{
                list.add(current);
                current = next;
            }
        }
        list.add(current); // add the last interval
        int length = list.size();
        int[][] res = new int[length][2];
        while(length > 0){
            res[length - 1] = list.get(length - 1);
            length--;
        }
        return res;
    }
}