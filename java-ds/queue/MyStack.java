package queue;

import java.util.ArrayDeque;
import java.util.Queue;

class MyStack {

    Queue<Integer> q1 = new ArrayDeque<>();

    public MyStack() {
    }

    //Pushes element x to the top of the stack.
    public void push(int x) {
        q1.offer(x);
        for(int i=0;i<q1.size()-1;i++){
            q1.offer(q1.poll());
        }
    }
    //Removes the element on the top of the stack and returns it.
    public int pop() {
        return q1.remove();
    }

    public int top() {

        return q1.peek();
    }

    public boolean empty() {
        return q1.isEmpty();
    }
}

/**
 * Your MyStack object will be instantiated and called as such:
 * MyStack obj = new MyStack();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.top();
 * boolean param_4 = obj.empty();
 */
