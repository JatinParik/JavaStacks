import java.util.Stack;

public class PrefixToPostfix {
    
    static String prefixToPostfix(String prefix) {
        Stack<String> st = new Stack<>();
        for(int i = prefix.length()-1; i>=0; i--) {
            char ch = prefix.charAt(i);
            if(ch>=48 && ch<=57) st.push(ch+"");
            else {
                String s1 = st.pop();
                String s2 = st.pop();
                String ans = s1 + s2 + ch;
                st.push(ans);
            }
        }
        return st.pop();
    }
    public static void main(String[] args) {
        String prefix = "+-95/*346";
        String postfix = prefixToPostfix(prefix);
        System.out.println("Prefix Expression : " + prefix); 
        System.out.println("Postfix Expression : " + postfix);
    }
}
