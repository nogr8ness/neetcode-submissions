class MinStack {

    /*
        Stack: 3, 4, 3, 2, 1
        Extra: 3, 3, 3, 2, 1
    */

    private Stack<Integer> stack;

    //Stack to keep track of minimum
    private Stack<Integer> currentMin;

    public MinStack() {
        stack = new Stack<>();
        currentMin = new Stack<>();
    }
    
    public void push(int val) {
        stack.push(val);

        //Push the minimum of current value on extra stack and current element
        if(!currentMin.empty())
            currentMin.push(Math.min(currentMin.peek(), val));
        else
            currentMin.push(val);
    }
    
    public void pop() {
        stack.pop();
        currentMin.pop();
    }
    
    public int top() {
        return stack.peek();
    }
    
    public int getMin() {
        return currentMin.peek();
    }
}
