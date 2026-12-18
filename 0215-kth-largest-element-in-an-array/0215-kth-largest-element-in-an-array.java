class Solution {
    public int findKthLargest(int[] nums, int k) {
        int res = 0;
        // sort it or use pq
        PriorityQueue<Integer> pq = new PriorityQueue<>((a,b) -> Integer.compare(b, a));
        for(int num: nums){
            pq.offer(num);
        }
        while( k > 0){
            res = pq.poll();
            k--;
        }
        return res;
        
    }
}