class Solution {
    public boolean isValid(String s) {
        // use stack to pop in and pop out the matching paprentheses
        // if left, pop in 
        // if right, pop out
        // if stack is empty at last, true;
        // if stack is not empty at last, or already empty before finish the string traverse, false; not mathching, false;
        Deque<Character> stack = new ArrayDeque<>();
        for(char c : s.toCharArray()){
            if(c == '(') stack.push(')');
            if(c == '[') stack.push(']');
            if(c == '{') stack.push('}');
            if(c == ')' || c == ']' || c == '}'){
                if(stack.isEmpty()) return false;
                char temp = stack.pop();
                if(temp != c) return false;
            }
        }
        return stack.isEmpty();
        
    }
}