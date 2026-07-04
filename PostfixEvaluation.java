import java.util.Stack;

public class PostfixEvaluation {
    
    static int postfixCalculation(String postfix) {
        Stack<Integer> st = new Stack<>();
        for(int i = 0; i<postfix.length(); i++) {
            char ch = postfix.charAt(i);
            if(ch>=48 && ch<=57) st.push(ch-48);
            else {
                int num1 = st.pop();
                int num2 = st.pop();
                if(ch=='+') st.push(num1 + num2);
                else if(ch=='-') st.push(num2-num1);
                else if(ch=='*') st.push(num1*num2);
                else st.push(num2/num1);
            }
        }
        return st.pop();
    }
    public static void main(String[] args) {
        String postfix = "953+4*6/-";
        int result = postfixCalculation(postfix);
        System.out.println("Postfix expression : " + postfix + ", Value : " + result);
    }
}
