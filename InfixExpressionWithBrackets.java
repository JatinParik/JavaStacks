import java.util.Stack;

public class InfixExpressionWithBrackets {
    
    static int infixCalculation(String str) {
        if(str.length()==0) return 0;
        Stack<Integer> st = new Stack<>();
        int i = 0;
        while(i<str.length()) {
            char ch = str.charAt(i++);
            int num = 0;
            boolean flag = false;
            if(ch=='(') {
                int j = i;
                while(str.charAt(i) != ')') i++;
                num = infixCalculation(str.substring(j, i++));
            }
            else if(ch>=48 && ch<=57) num = ch-48;
            else if(str.charAt(i)=='(') {
                int j = ++i;
                while(str.charAt(i) != ')') i++;
                num = infixCalculation(str.substring(j, i++));
                flag = true;
            }
            if(ch=='*') {
                if(flag) num *= st.pop();
                else num = st.pop()*(str.charAt(i++)-48);
            }
            else if(ch=='/') {
                if(flag) num = st.pop()/num;
                else num = st.pop()/(str.charAt(i++)-48);
            }
            else if(ch=='-') {
                if(flag) num *= -1;
                else num = (str.charAt(i++)-48)*(-1);  
            }
            else if(ch=='+') {
                if(!flag) num = (str.charAt(i++)-48);
            } 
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
            else if(op.isEmpty() || ch=='(' || op.peek()=='(') op.push(ch);
            else if(ch==')'){
                while(op.peek() != '(') {
                    int num1 = val.pop();
                    int num2 = val.pop();
                    if(op.peek()=='+') val.push(num2+num1);
                    else if(op.peek()=='-') val.push(num2-num1);
                    else if(op.peek()=='*') val.push(num2*num1);
                    else val.push(num2/num1);
                    op.pop();
                }
                op.pop();
            }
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
        String str = "9+7*3-(4/2+3)*2";
        int result = infixCalculation(str);
        int result2 = infixCalculation2(str);
        System.out.println(result);
        System.out.println(result2);
    }
}
