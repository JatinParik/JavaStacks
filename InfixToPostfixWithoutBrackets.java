import java.util.Stack;

public class InfixToPostfixWithoutBrackets {
    
    static String postfixCalculation(String infix) {
        Stack<String> st = new Stack<>();
        Stack<Character> op = new Stack<>();
        int idx = infix.length()-1;
        while(idx>=0) {
            char ch = infix.charAt(idx);
            if(ch>=48 && ch<=57) {
                st.push(ch+"");
                idx--;
            }
            else if(op.isEmpty() || ch=='*' || ch=='/' || (op.peek()!='*' && op.peek()!='/')) {
                op.push(ch);
                idx--;
            }
            else {
                String s1 = st.pop();
                String s2 = st.pop();
                String ans = s1 + s2 + op.pop();
                st.push(ans);
            } 
        }
        while(st.size()>1) {
            String s1 = st.pop();
            String s2 = st.pop();
            String ans = s1 + s2 + op.pop();
            st.push(ans);
        }
        return st.pop();
    }

    static String postfixCalculation2(String infix) {
        Stack<String> st = new Stack<>();
        Stack<Character> op = new Stack<>();
        for(int i = 0; i<infix.length(); i++) {
            char ch = infix.charAt(i);
            if(ch>=48 && ch<=57) st.push(ch+"");
            else if(op.isEmpty() || ((ch=='*' || ch=='/') && (op.peek()=='+' || op.peek()=='-'))) op.push(ch);
            else {
                String s1 = st.pop();
                String s2 = st.pop();
                String ans = s2 + s1 + op.pop();
                st.push(ans);
                op.push(ch);
            }
        }
        while(st.size()>1) {
            String s1 = st.pop();
            String s2 = st.pop();
            String ans = s2 + s1 + op.pop();
            st.push(ans);
        }
        return st.pop();
     }
    public static void main(String[] args) {
        String infix = "9-5+3*4/6";
        String postfix1 = postfixCalculation(infix);
        String postfix2 = postfixCalculation2(infix);
        System.out.println("Infix Expression : " + infix);
        System.out.println("Postfix Expression : " + postfix1);
        System.out.println("Postfix Expression : " + postfix2);
    }
}
