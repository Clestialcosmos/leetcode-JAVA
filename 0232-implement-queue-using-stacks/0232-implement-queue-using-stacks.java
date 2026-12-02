class MyQueue {

    Stack<Integer> a1;
    Stack<Integer> a2;

    public MyQueue() {
        a1 = new Stack<>();
        a2 = new Stack<>();
    }
    
    public void push(int x) {
        a1.push(x);
    }
    
    public int pop() {
        if(a2.isEmpty()){
            while(!a1.isEmpty()){
                a2.push(a1.pop());
            }
        }
        return a2.pop();
    }
    
    public int peek() {
        if(a2.isEmpty()){
            while(!a1.isEmpty()){
                a2.push(a1.pop());
            }
        }
        return a2.peek();
    }
    
    public boolean empty() {
        return a1.isEmpty() && a2.isEmpty();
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