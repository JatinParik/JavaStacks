import java.util.Stack;

public class DeleteAnElement {

    static void delete(Stack<Integer> st, int idx) {
        if(idx>=st.size() || idx<0) {
            System.out.println("Enter a valid index");
            return;
        }
        Stack<Integer> gt = new Stack<>();
        while(st.size() > idx) {
            gt.push(st.pop());
        }
        gt.pop();
        while(gt.size() > 0) {
            st.push(gt.pop());
        }
    }

    static void deleteFromBottom(Stack<Integer> st) {
        Stack<Integer> gt = new Stack<>();
        while(st.size() > 1) {
            gt.push(st.pop());
        }
        st.pop();
        while(gt.size() > 0) {
            st.push(gt.pop());
        }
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
        delete(st, 2);
        System.out.println(st);
        deleteFromBottom(st);
        System.out.println(st);
    }
}
