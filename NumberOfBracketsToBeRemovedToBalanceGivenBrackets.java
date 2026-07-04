import java.util.Scanner;
import java.util.Stack;

public class NumberOfBracketsToBeRemovedToBalanceGivenBrackets {

    //Methods below are for : the number of brackets to be removed or added to balance the given brackets and in case of number of brackets to be added the case : ")(" is considered to have an answer 2

    static int numOfBrackets(String str) {  
        int sum = 0;
        int num = 0;
        Stack<Character> st = new Stack<>();
        for(int i = 0; i<str.length(); i++) {
            st.push(str.charAt(i));
        } 
        while(st.size() > 0) {
            if(sum < 0) {
                sum = 0;
                num++;
            }
            if(st.pop() == ')') sum++;
            else sum--;
        }
        return sum+num;
    }

    static int numOfBrackets2(String str) { 
        int num = 0; 
        Stack<Character> st = new Stack<>();
        for(int i = 0; i<str.length(); i++) {
            char ch = str.charAt(i);
            if(ch=='(') st.push(ch);
            else {
                if(st.isEmpty()) num++;
                else st.pop();
            }
        }
        return st.size() + num;
    }

    static int numOfBrackets3(String str) {  
        int sum = 0;
        int num = 0;
        for(int i = 0; i<str.length(); i++) {
            char ch = str.charAt(i);
            if(ch=='(') sum++;
            else {
                if(sum==0) num++;
                else sum--;
            }
        }
        return sum+num;
    }
    
    //Methods below are for number of brackets to be added to balance the given brackets and if answer for this type of case : ")(" is considered zero

    // static int numOfBrackets(String str) {
    //     int sum = 0;
    //     Stack<Character> st = new Stack<>();
    //     for(int i = 0; i<str.length(); i++) {
    //         st.push(str.charAt(i));
    //     }
    //     while(st.size() > 0) {
    //         if(st.pop() == ')') sum++;
    //         else sum--;
    //     }
    //     return Math.abs(sum);
    // }



    // static int numOfBrackets2(String str) {
    //     int sum = 0;
    //     Stack<Character> st = new Stack<>();
    //     for(int i = 0; i<str.length(); i++) {
    //         char ch = str.charAt(i);
    //         if(ch=='(') st.push(ch);
    //         else {
    //             if(st.isEmpty()) sum--;
    //             else st.pop();
    //         }
    //     }
    //     return Math.abs(st.size() + sum);
    // }

    // static int numOfBrackets3(String str) {
    //     int sum = 0;
    //     for(int i = 0; i<str.length(); i++) {
    //         char ch = str.charAt(i);
    //         if(ch=='(') sum++;
    //         else sum--;
    //     }
    //     return Math.abs(sum);
    // }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter brackets : ");
        String str = sc.next();
        System.out.println("Number of brackets required to balance : " + numOfBrackets(str));
        System.out.println("Number of brackets required to balance : " + numOfBrackets2(str));
        System.out.println("Number of brackets required to balance : " + numOfBrackets3(str));
    }
}
