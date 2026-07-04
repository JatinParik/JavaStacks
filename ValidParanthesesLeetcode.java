import java.util.Scanner;
import java.util.Stack;

public class ValidParanthesesLeetcode {

    static boolean isValid(String str) {
        if(str.length() % 2 != 0) return false;
        Stack<Character> st = new Stack<>();
        for(int i = 0; i<str.length(); i++) {
            char ch = str.charAt(i);
            if(ch == '(' || ch == '{' || ch == '[') st.push(ch);
            else if(ch == ')') {
                if(st.isEmpty() || st.peek()== '{' || st.peek()=='[') return false;
                else st.pop();
            }
            else if(ch == '}') {
                if(st.isEmpty() || st.peek()== '(' || st.peek()=='[') return false;
                else st.pop();
            }
            else {
                if(st.isEmpty() || st.peek()== '(' || st.peek()=='{') return false;
                else st.pop();
            }
        }
        boolean result = st.isEmpty();
        return result;
    }

    static boolean isValid2(String s) {
        if(s.length() % 2 != 0) return false;
        Stack<Character> st = new Stack<>();
        for(int i = 0; i<s.length(); i++) {
            char ch = s.charAt(i);
            if(ch == '(' || ch == '{' || ch == '[') st.push(ch);
            if(st.isEmpty()) return false;
            if(ch == ')') {
                if(st.peek()=='(') st.pop();
                else return false;
            }
            else if(ch == '}') {
                if(st.peek() == '{') st.pop();
                else return false;
            }
            else {
                if(st.peek() == '[') st.pop();
                else return false;
            }
        }
        return st.isEmpty();
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter brackets : ");
        String str = sc.next();
        if(isValid(str)) System.out.println("Yes the brackets are valid");
        else System.out.println("No the brackets are not valid");
        if(isValid2(str)) System.out.println("Yes the brackets are valid");
        else System.out.println("No the brackets are not valid");
    }
}
