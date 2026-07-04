import java.util.Stack;

public class InfixToPrefixWithBrackets {
    
    static String prefixCalculation(String infix) {
        Stack<String> st = new Stack<>();
        Stack<Character> op = new Stack<>();
        int idx = infix.length()-1;
        while(idx>=0) {
            char ch = infix.charAt(idx);
            if(ch>=48 && ch<=57) {
                st.push(ch+"");
                idx--;
            }
            else if(ch=='(') {
                while(op.peek() != ')') {
                    String s1 = st.pop();
                    String s2 = st.pop();
                    String ans = op.pop() + s1 + s2;
                    st.push(ans);
                }
                op.pop();
                idx--;
            }
            else if(op.isEmpty() || ch=='*' || ch=='/' || (op.peek()!='*' && op.peek()!='/') || ch==')') {
                op.push(ch);
                idx--;
            }
            else {
                String s1 = st.pop();
                String s2 = st.pop();
                String ans = op.pop() + s1 + s2;
                st.push(ans);
            } 
        }
        while(st.size()>1) {
            String s1 = st.pop();
            String s2 = st.pop();
            String ans = op.pop() + s1 + s2;
            st.push(ans);
        }
        return st.pop();
    }

    static String prefixCalculation2(String infix) {
        Stack<String> st = new Stack<>();
        Stack<Character> op = new Stack<>();
        for(int i = 0; i<infix.length(); i++) {
            char ch = infix.charAt(i);
            if(ch>=48 && ch<=57) st.push(ch+"");
            else if(ch==')') {
                while(op.peek() != '(') {
                    String s1 = st.pop();
                    String s2 = st.pop();
                    String ans = op.pop() + s2 + s1;
                    st.push(ans);
                }
                op.pop();
            }
            else if(op.isEmpty() || ch=='(' || op.peek()=='(' || ((ch=='*' || ch=='/') && (op.peek()=='+' || op.peek()=='-'))) op.push(ch);
            else {
                String s1 = st.pop();
                String s2 = st.pop();
                String ans = op.pop() + s2 + s1;
                st.push(ans);
                op.push(ch);
            }
        }
        while(st.size()>1) {
            String s1 = st.pop();
            String s2 = st.pop();
            String ans = op.pop() + s2 + s1;
            st.push(ans);
        }  
        return st.pop();
    }

    
    public static void main(String[] args) {
        String infix = "9-(5+3)*4/6";
        String prefix1 = prefixCalculation(infix);
        String prefix2 = prefixCalculation2(infix);
        System.out.println("Infix Expression : " + infix);
        System.out.println("Prefix Expression : " + prefix1);
        System.out.println("Prefix Expression : " + prefix2);
    }
}
