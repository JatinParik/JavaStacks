import java.util.Stack;

public class InfixExpressionWithoutBrackets {

    static int infixCalculation(String str) {
        Stack<Integer> st = new Stack<>();
        st.push(str.charAt(0)-48);
        int i = 1;
        while(i<str.length()) {
            char ch = str.charAt(i++);
            int num;
            if(ch=='*') num = st.pop()*(str.charAt(i++)-48);
            else if(ch=='/') num = st.pop()/(str.charAt(i++)-48);
            else if(ch=='-') num = (str.charAt(i++)-48)*(-1);  
            else num = (str.charAt(i++)-48);
            st.push(num);
        }
        int result = 0;
        while(st.size()>0) result += st.pop();
        return result;
    }

    static int infixCalculation2(String str) {
        Stack<Integer> val = new Stack<>();
        Stack<Character> op = new Stack<>();
        for(int i = 0; i<str.length(); i++) {
            char ch = str.charAt(i);
            if(ch>=48 && ch<=57) val.push(ch-48);
            else if(op.isEmpty()) op.push(ch);
            else if((ch=='*' || ch=='/') && (op.peek()=='+' || op.peek()=='-')) op.push(ch);
            else {
                int num1 = val.pop();
                int num2 = val.pop();
                if(op.peek()=='*') val.push(num2*num1);
                else if(op.peek()=='/') val.push(num2/num1);
                else if(op.peek()=='-') val.push(num2-num1);
                else val.push(num2+num1);
                op.pop();
                op.push(ch);
            }
        }
        while(val.size()>1) {
            int num1 = val.pop();
            int num2 = val.pop();
            if(op.peek()=='*') val.push(num2*num1);
            else if(op.peek()=='/') val.push(num2/num1);
            else if(op.peek()=='-') val.push(num2-num1);
            else val.push(num2+num1);
            op.pop();
        }
        return val.pop();
    }
    public static void main(String[] args) {
        String str = "5*9-2+4/2+6";
        int result = infixCalculation(str);
        int result2 = infixCalculation2(str);
        System.out.println(result);
        System.out.println(result2);
    }
}
