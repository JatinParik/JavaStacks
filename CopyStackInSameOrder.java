import java.util.Stack;

public class CopyStackInSameOrder {

    static Stack<Integer> copy(Stack<Integer> st) {
        Stack<Integer> st2 = new Stack<>();
        int[] arr = new int[st.size()];
        for(int i = 0; i<arr.length; i++) {
            arr[i] = st.pop();
        }
        for(int i = arr.length-1; i>=0; i--) {
            st2.push(arr[i]);
        }
        for(int i = arr.length-1; i>=0; i--) {
            st.push(arr[i]);
        }
        return st2;
    }

    static Stack<Integer> move(Stack<Integer> st) {
        Stack<Integer> st2 = new Stack<>();
        int[] arr = new int[st.size()];
        for(int i = 0; i<arr.length; i++) {
            arr[i] = st.pop();
        }
        for(int i = arr.length-1; i>=0; i--) {
            st2.push(arr[i]);
        }
        return st2;
    }

    static Stack<Integer> move2(Stack<Integer> st) {
        Stack<Integer> st2 = new Stack<>();
        while(st.size() > 0) {
            st2.push(st.pop());
        }
        Stack<Integer> st3 = new Stack<>();
        while(st2.size() > 0) {
            st3.push(st2.pop());
        }
        return st3;
    }

    static Stack<Integer> move3(Stack<Integer> st, Stack<Integer> st2) {
        if(st.size()==0) return null;
        int val = st.pop();
        move3(st, st2);
        st2.push(val);
        return st2;
    }
    
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        System.out.println(st);
        Stack<Integer> st2 = move3(st, new Stack<Integer>());
        System.out.println(st2);
        // st.pop();
        System.out.println(st);
        System.out.println(st2);
    }
}
