import java.util.Stack;

public class PrintStack {

    static void print(Stack<Integer> st) {
        Stack<Integer> gt = new Stack<>();
        while(st.size() > 0) {
            gt.push(st.pop());
        }
        while(gt.size() > 0) {
            st.push(gt.peek());
            System.out.print(gt.pop() + " ");
        }
        System.out.println();
    }

    static void print2(Stack<Integer> st) {  //using recursion
        if(st.size()==0) return;
        int val = st.pop();
        print2(st);
        st.push(val);
        System.out.print(val + " ");
    }

    static void print3(Stack<Integer> st) {
        int[] arr = new int[st.size()];
        int i = 0;
        while(st.size() > 0) {
            arr[i] = st.pop();
            i++;  // i--> size of array
        }
        for(int j = i-1; j>=0; j--) {
            st.push(arr[j]);
            // System.out.print(arr[j] + " ");
            System.out.print(st.peek() + " ");
        }
        System.out.println();
    } 

    static void printReverse(Stack<Integer> st) {
        if(st.size() == 0) return;
        int val = st.pop();
        System.out.print(val + " ");
        printReverse(st);
        st.push(val);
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
        System.out.println();
        print2(st);
        System.out.println("\n" + st);
        print(st);
        System.out.println(st);
        print3(st);
        System.out.println(st);
        printReverse(st);
        System.out.println("\n" + st);
    }
}
