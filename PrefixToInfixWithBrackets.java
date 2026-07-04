import java.util.Stack;

public class PrefixToInfixWithBrackets {
    
    static String prefixToInfix(String prefix) {
        Stack<String> st = new Stack<>();
        for(int i = prefix.length()-1; i>=0; i--) {
            char ch = prefix.charAt(i);
            if(ch>=48 && ch<=57) {
                st.push(ch+"");
            } else {
                String s1 = st.pop();
                String s2 = st.pop();
                String ans = "(" + s1 + ch + s2 + ")"; 
                st.push(ans);
            }
        }
        return st.pop();
    }
    public static void main(String[] args) {
        String prefix = "+-95/*346";
        String infix = prefixToInfix(prefix);
        System.out.println("Prefix Expression : " + prefix);
        System.out.println("Infix Expression : " + infix);
    }
}
