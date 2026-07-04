import java.util.Scanner;
import java.util.Stack;

public class CheckBalancedBrackets {
    
    static boolean isBalanced(String str) {  // O(n) -> T.C and S.C and two passes
        int sum = 0;
        Stack<Character> st = new Stack<>();
        for(int i = 0; i<str.length(); i++) {
            st.push(str.charAt(i));
        }
        while(st.size() > 0) {
            if(sum < 0) return false;
            if(st.pop() == ')') sum++;
            else sum--;
        }
        return sum==0;
    }

    static boolean isBalanced2(String str) {   //One pass but still both T.C and S.C are O(n)
        Stack<Character> st = new Stack<>();
        for(int i = 0; i<str.length(); i++) {
            char ch = str.charAt(i);
            if(ch=='(') st.push(ch);
            else {
                if(st.isEmpty()) return false;
                else st.pop();
            }
        }
        return st.isEmpty();
    }

    static boolean isBalanced3(String str) {  //One pass and T.C is O(n) but S.C is O(1)
        int sum = 0;
        for(int i = 0; i<str.length(); i++) {
            char ch = str.charAt(i);
            if(ch=='(') sum++;
            else {
                if(sum==0) return false;
                else sum--;
            }
        }
        return sum==0;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter brackets : ");
        String str = sc.next();
        if(isBalanced(str)) System.out.println("Yes the brackets are balanced");
        else System.out.println("No the brackets are not balanced");
        if(isBalanced2(str)) System.out.println("Yes the brackets are balanced");
        else System.out.println("No the brackets are not balanced");
        if(isBalanced3(str)) System.out.println("Yes the brackets are balanced");
        else System.out.println("No the brackets are not balanced");
    }
}
