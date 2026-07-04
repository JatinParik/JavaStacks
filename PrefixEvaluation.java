import java.util.Stack;

public class PrefixEvaluation {
    
    static int prefixCalculation(String prefix) {
        Stack<Integer> st = new Stack<>();
        for(int i = prefix.length()-1; i>=0; i--) {
            char ch = prefix.charAt(i);
            if(ch>=48 && ch<=57) st.push(ch-48);
            else {
                int num1 = st.pop();
                int num2 = st.pop();
                if(ch=='*') st.push(num1*num2);
                else if(ch=='/') st.push(num1/num2);
                else if(ch=='+') st.push(num1+num2);
                else st.push(num1-num2);
            }
        }
        return st.pop();
    }
    public static void main(String[] args) {
        String prefix = "+-95/*346";
        int value = prefixCalculation(prefix);
        System.out.println("Prefix Expression : " + prefix);
        System.out.println("Value : " + value);
    }
}
