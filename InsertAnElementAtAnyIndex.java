import java.util.Stack;

public class InsertAnElementAtAnyIndex {
    
    static void insert(Stack<Integer> st, int idx, int val) {
        if(idx>st.size() || idx<0) {
            System.out.println("Enter a valid index");
            return;
        }
        int n = st.size();
        Stack<Integer> gt = new Stack<>();
        for(int i = 0; i<n-idx; i++) {
            gt.push(st.pop());
        }
        st.push(val);
        while(gt.size() > 0) {
            st.push(gt.pop());
        }
    }

    static void insert2(Stack<Integer> st, int idx, int val) {
        if(idx>st.size() || idx<0) {
            System.out.println("Enter a valid index");
            return;
        }
        Stack<Integer> gt = new Stack<>();
        while(st.size() > idx) {
            gt.push(st.pop());
        }
        st.push(val);
        while(gt.size() > 0) {
            st.push(gt.pop());
        }
    }

    static void insertAtBottom(Stack<Integer> st, int val) {   //using recursion
        if(st.size()==0) {
            st.push(val);
            return;
        }
        int num = st.pop();
        insertAtBottom(st, val);
        st.push(num);
    }

    static void insertAt(Stack<Integer> st, int idx, int val) {
        if(idx > st.size() || idx<0) {
            System.out.println("Enter a valid index");
            return;
        }
        if(st.size()==idx) {
            st.push(val);
            return;
        }
        int num = st.pop();
        insertAt(st, idx, val);
        st.push(num);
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
        insert2(st, 2, 7);
        System.out.println(st);
        insertAtBottom(st, 9);
        System.out.println(st);
        insertAt(st, 2, 8);
        System.out.println(st);
    }
}
