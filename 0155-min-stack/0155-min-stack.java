class MinStack {
    // normal stack with an extra method to get min in O(1)
    // keep tracking the min of the stack
    // use 2 stack
    // a normal one. and another to track min_until_now
    Deque<Integer> stack = new ArrayDeque<>();
    Deque<Integer> minStack = new ArrayDeque<>();
    public MinStack() {
        
    }
    
    public void push(int value) {
        // push
        stack.push(value);
        if(minStack.isEmpty()) minStack.push(value);
        else minStack.push(Math.min(value, minStack.peek()));
    }
    
    public void pop() {
        stack.pop();
        minStack.pop();
    }
    
    public int top() {
        return stack.peek();
    }
    
    public int getMin() {
        return minStack.peek();
        
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */