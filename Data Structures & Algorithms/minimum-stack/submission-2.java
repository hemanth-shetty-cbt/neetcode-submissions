class MinStack {

    Stack<Integer> st;
    Stack<Integer> minStack;
    int min;


    public MinStack() {
        st = new Stack<>();
        minStack = new Stack<>();

    }
    
    public void push(int val) {

        st.push(val);

        if (minStack.isEmpty()) {
            minStack.push(val);
        } else {
            minStack.push(Math.min(minStack.peek(), val));
        }
        
    }
    
    public void pop() {

        st.pop();
        minStack.pop();
        
    }
    
    public int top() {

        return st.peek();
        
    }
    
    public int getMin() {
        return minStack.peek();
        
    }
}
