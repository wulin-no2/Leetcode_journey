class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        // we want to start to calculate from the furtherest car
        // also, we need to know how long it takes to arrive so we can see if they can become a fleet
        // make a int[][] position, time array sorted by position
        double[] time = new double[position.length];
        double[][] cars = new double[position.length][2];
        for(int i = 0 ; i < position.length ; i++){
            time[i] = (double)(target - position[i]) / speed[i];
            cars[i][0] = position[i]; 
            cars[i][1] = time[i]; 
        }
        Arrays.sort(cars, (a,b) -> Double.compare(b[0], a[0])); // it should sort from target to back
        // if back car time is smaller than front car time, they become a fleet
        int res = 0;
        double currTime = cars[0][1];
        for(int i = 0 ; i < position.length - 1; i++){
            if(cars[i + 1][1] <= currTime){ // merge
                // currTime = cars[i + 1][1]; // we don't change currTime if merged
            } else{ // fleet + 1
                res++;
                currTime = cars[i + 1][1];
            }
        }
        return res + 1;
    }
}