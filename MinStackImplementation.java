import java.util.Stack;

class MinStack {
    Stack<Integer> st;
    Stack<Integer> gt;

    public MinStack() {
        st = new Stack<>();
        gt = new Stack<>();
    }
    
    public void push(int value) {
        if(st.size() > 0) {
            if(value <= gt.peek())  gt.push(value);
        } else  gt.push(value);
        st.push(value);
    }
    
    public void pop() {
        if(st.peek().equals(gt.peek()))  gt.pop();
        st.pop();
    }
    
    public int top() {
        return st.peek();
    }
    
    public int getMin() {
        return gt.peek();
    }
}

class MinStack2 {
    Node topPointer = null;
    Stack<Integer> st;
    int minElement = Integer.MAX_VALUE;

    public MinStack2() {
        st = new Stack<>();
    }
    
    public void push(int value) {
        Node n = new Node(value);
        if(topPointer == null) {
            topPointer = n;
        } else {
            n.next = topPointer;
            topPointer = n;
        }
        if(value <= minElement) {
            minElement = value;
            st.push(value);
        }
    }
    
    public void pop() {
        if(st.peek() == topPointer.val) {
            st.pop();
            if(st.size() > 0) minElement = st.peek();
            else minElement = Integer.MAX_VALUE;
        } 
        topPointer = topPointer.next;
    }
    
    public int top() {
        return topPointer.val;
    }
    
    public int getMin() {
        return minElement;
    }
}

class Node {
    int val;
    Node next;
    Node(int val) {
        this.val = val;
    }
}

class MinStack3 {
    Stack<Integer> st = new Stack<>();
    int min;

    public MinStack3() {
    }
    
    public void push(int value) {
        if(st.size()==0) {
            min = value;
        } else {
            if(value<=min) {
                st.push(min);
                min = value;
            }
        }
        st.push(value);
    }
    
    public void pop() {
        if(st.peek()==min) {
            st.pop();
            min = st.pop();
        } else st.pop();
    }
    
    public int top() {
        return st.peek();
    }
    
    public int getMin() {
        return min;
    }
}

class MinStack4 {
    Stack<Integer> st = new Stack<>();
    int min;

    public MinStack4() {
    }
    
    public void push(int value) {
        if(st.size()==0) {
            min = value;
            st.push(value);
        } else {
            if(value < min) {
                st.push(2*value-min);
                min = value;
            } else st.push(value);
        }
     }
    
    public void pop() {
        if(st.peek()<min) {
            min = 2*min - st.pop();
        } else st.pop();
    }
    
    public int top() {
        if(st.peek()<min) return min;
        return st.peek();
    }
    
    public int getMin() {
        return min;
    }
}


public class MinStackImplementation {

    public static void main(String[] args) {
        MinStack m = new MinStack();
        m.push(512);
        m.push(-1024);
        m.push(-1024);
        m.push(512);
        m.pop();
        System.out.println(m.getMin());
        m.pop();
        System.out.println(m.getMin());
        m.pop();
        System.out.println(m.getMin());
    }
}

