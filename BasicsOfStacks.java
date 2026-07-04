import java.util.Scanner;
import java.util.Stack;

public class BasicsOfStacks {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack<Integer> st = new Stack<>();   //--> STL implementation of stack...STL stands for Standard Template Library
        st.push(4);
        st.push(3);
        st.push(2);
        st.push(1);
        for(int n : st) {   //for each loop for stacks
            System.out.print(n + " ");
        }
        System.out.println();
        System.out.print("Enter elements : ");
        for(int i = 0; i<2; i++) {
            st.push(sc.nextInt());
        }
        System.out.println(st);  //prints complete stack 
        while(st.size() != 1) {  //accessing first element
            st.pop();
        }
        System.out.println(st.peek());  //accessing the topmost element without deleting it
        System.out.println(st.isEmpty());  //tells whether the stack is empty or not
    }
}
