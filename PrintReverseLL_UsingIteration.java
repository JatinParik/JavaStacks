import java.util.Stack;

public class PrintReverseLL_UsingIteration {
    
    static void printReverse(Node head) {
        Stack<Integer> st = new Stack<>();
        while(head != null) {
            st.push(head.val);
            head = head.next;
        }
        while(!st.isEmpty()) {
            System.out.print(st.pop() + " ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Node a = new Node(1);
        Node b = new Node(2);
        Node c = new Node(3);
        Node d = new Node(4);
        Node e = new Node(5);
        Node f = new Node(6);
        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
        e.next = f;
        printReverse(a);
    }
}
