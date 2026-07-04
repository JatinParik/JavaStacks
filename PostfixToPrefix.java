import java.util.Stack;

public class PostfixToPrefix {
   
    static String postfixToPrefix(String postfix) {
        Stack<String> st = new Stack<>();
        for(int i = 0; i<postfix.length(); i++) {
            char ch = postfix.charAt(i);
            if(ch>=48 && ch<=57) st.push(ch + "");
            else {
                String s1 = st.pop();
                String s2 = st.pop();
                String ans = ch + s2 + s1;
                st.push(ans);
            }
        }
        return st.pop();
    }
    public static void main(String[] args) {
        String postfix = "95-34*6/+";
        String prefix = postfixToPrefix(postfix);
        System.out.println("Postfix Expression : " + postfix);
        System.out.println("Infix Expression : " + prefix);
    }
}
