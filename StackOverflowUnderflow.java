import java.util.Stack;

public class StackOverflowUnderflow {

    static void underflow(Stack<Integer> st) {
        while(!st.isEmpty()) {
            st.pop();
        }
        // 1 2 3 4 5
        // 1 2 3 4 
        // 1 2 3 
        // 1 2 
        // 1 
        // -  (empty stack)
        st.pop(); //---> gives an error as we can't pop() or peek() in an empty stack. This is called stack underflow
    }

    static void overflow(Stack<Integer> st) {
        overflow(st);  //---> fills the memory as there is no base case
        //when memory gets full and we are still pushing new elements into the stack then it will give an error. This is called stack overflow
    }
    
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        st.push(5);
        // underflow(st);
        overflow(st);
    }
}
