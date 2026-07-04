class Stacks {    //Implementation using arrays 
    private int topPointer = -1;
    private int capacity;
    private int[] arr;
    //int[] arr = new int[capacity];  --> if we initialize the array here then array of length zero will be created because when an object is created then JVM first allocates memory to it in heap and then initializes the instance variables and give the default values to non initialized varibles. Therefore "capacity" gets the value 0 and arr will be created of size 0
    Stacks(int capacity) {
        this.capacity = capacity;
        arr = new int[capacity];
    }
    void push(int val) {
        if(topPointer==capacity-1) {
            System.out.println("Stack Overflow");
            return;
        }
        arr[++topPointer] = val;
    }
    int pop() {
        if(topPointer<0) {
            System.out.println("Stack Underflow");
            return -1;
        }
        return arr[topPointer--];
    }
    int peek() {
        return arr[topPointer];
    }
    int size() {
        return topPointer+1;
    }
    boolean isEmpty() {
        return topPointer+1==0;
    }
    boolean isFull() {
        return topPointer==capacity-1;
    }
    int capacity() {
        return capacity;
    }
    void displayStack() {
        for(int i = 0; i<=topPointer; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}

class Node {
    int val;
    Node next;
    Node(int val) {
        this.val = val;
    }
}

class Stack2 {   //Implementation using linked lists
    private Node topPointer;
    private int size;
    void push(int val) {
        Node temp = new Node(val);
        temp.next = topPointer;
        topPointer = temp;
        size++;
    }
    int pop() {
        if(topPointer==null) {
            System.out.println("Stack Underflow");
            return -1;
        }
        size--;
        int x = topPointer.val;
        topPointer = topPointer.next;
        return x;
    }
    int peek() {
        if(topPointer==null) {
            System.out.println("Stack Underflow");
            return -1;
        }
        return topPointer.val;
    }
    int size() {
        return size;
    }
    boolean isEmpty() {
        return topPointer==null;
    }
    void displayStack() {
        display(topPointer);
        System.out.println();
    }
    private void display(Node head) {
        if(head==null) return;
        display(head.next);
        System.out.print(head.val + " ");
    }
    void displayReverse() {
        Node temp = topPointer;
        while(temp != null) {
            System.out.print(temp.val + " ");
            temp = temp.next;
        }
        System.out.println();
    }
}

public class StackImplementation {
    
    public static void main(String[] args) {
        Stacks st = new Stacks(10);
        for(int i = 1; i<=10; i++) {
            st.push(i);
        }
        System.out.println("Size of stack is : " + st.size());
        st.displayStack();
        st.push(11);
        st.displayStack();
        System.out.print("Topmost element : " + st.peek());
        while(st.size() > 0) {
            st.pop();
        }
        st.displayStack();
        st.pop();
        Stack2 gt = new Stack2();
        for(int i = 1; i<=10; i++) {
            gt.push(i);
        }
        System.out.println("Size of stack is : " + gt.size());
        gt.displayStack();
        gt.push(11);
        gt.displayStack();
        System.out.println("Topmost element : " + gt.peek());
        System.out.println("Size of stack is : " + gt.size());
        while(gt.size() > 0) {
            gt.pop();
        }
        gt.displayStack();
        gt.pop();
        System.out.println("Size of stack is : " + gt.size());
    }
}
