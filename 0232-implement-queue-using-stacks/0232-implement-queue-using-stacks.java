class MyQueue {
    Stack<Integer> stack ; 
    Stack<Integer> st ; 
    public MyQueue() {
        st = new Stack<>();
        stack= new Stack<>();
    }    
    public void push(int x) {
        stack.push(x) ; 
        
    }
    
    public int pop() {
        int n = stack.size();
        for (int i =0 ;i<n ; i++){
            st.push(stack.pop());
        }
        int popped = st.pop();
         n = st.size(); 
        for (int i =0 ;i<n ; i++){
            stack.push(st.pop());
        }
        return popped ; 
    }
    
    public int peek() {
        int n = stack.size();
        for (int i =0 ;i<n ; i++){
            st.push(stack.pop());
        }
        int popped = st.peek();
        n = st.size(); 
        for (int i =0 ;i<n ; i++){
            stack.push(st.pop());
        }
        return popped ; 
    }
        
    
    public boolean empty() {
        int n = stack.size();
        if (n == 0) {
            return true ; 
        }
        return false; 
        
    }
}

/**
 * Your MyQueue object will be instantiated and called as such:
 * MyQueue obj = new MyQueue();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.peek();
 * boolean param_4 = obj.empty();
 */