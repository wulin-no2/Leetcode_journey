class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int[] res = new int[temperatures.length];
        Deque<Integer> stack = new ArrayDeque<>(); // next bigger one
        for(int i = 0; i < temperatures.length ; i++){
            int curr = temperatures[i];
            while(!stack.isEmpty() && curr > temperatures[stack.peek()]){ // 72
            int prevIndex = stack.pop(); //
            res[prevIndex] = i - prevIndex;
            }
            stack.push(i);
            
        }
        return res;
        
    }
}