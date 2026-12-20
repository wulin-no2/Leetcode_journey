class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        // binary search from 1 to piles.max
        int max = 0;
        int left = 1;
        for(int pile: piles){
            max = Math.max(max, pile);
        }
        while(left < max){ // FFFF[T]TTTT
            int mid = (left + max) / 2; // speed
            int time = 0;
            for(int pile: piles){
                time += (int)Math.ceil((double)pile / mid);
            }
            if(time > h){ // eat faster
                left = mid + 1;
            } else{
                max = mid;
            }
        }
        return left;
        
    }
}