import java.util.Stack;

public class ReverseStack {

    static void reverse(Stack<Integer> st) {  //using iteration
        Stack<Integer> gt = new Stack<>();
        Stack<Integer> ht = new Stack<>();
        while(st.size()>0)  gt.push(st.pop());
        while(gt.size()>0)  ht.push(gt.pop()); 
        while(ht.size()>0)  st.push(ht.pop());
    }

    static void reverse2(Stack<Integer> st) {   //using recursion
        if(st.size()==0) return; 
        int val = st.pop();
        reverse2(st);
        InsertAnElementAtAnyIndex.insertAtBottom(st, val);
        // Stack<Integer> gt = new Stack<>();   --> implementation of insertAtBottom()
        // while(st.size() > 0) {
        //     gt.push(st.pop());
        // }
        // st.push(val);
        // while(gt.size() > 0) {
        //     st.push(gt.pop());
        // }
    }
    
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        st.push(5);
        st.push(6);
        st.push(7);
        System.out.println(st);
        reverse2(st);
        System.out.println(st);
    }
}
