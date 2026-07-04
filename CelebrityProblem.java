import java.util.Stack;

public class CelebrityProblem {
    
    static int celebrityIndex(int[][] arr) {
        int ans = -1;
        for(int i = 0; i<arr.length; i++) {
            for(int j = 0; j<arr[i].length; j++) {
                if(arr[i][j]==1) {
                    if(i!=j) {
                        if(ans == i) ans = -1;
                        break;
                    }
                    else ans = i;
                }
            }
        }
        if(ans < 0) return -1;
        for(int i = 0; i<arr.length; i++) {
            if(arr[i][ans]==0) return -1;
        }
        return ans;
    }

    static int celebrityIndex2(int[][] arr) {
        Stack<Integer> st = new Stack<>();  //we can use stacks as there are total of n members so we can push them all into the stack and check for all of them directly by taking out 2 elements from stack at a time and can leave a final potential candedate in the stack
        for(int i = 0; i<arr.length; i++) {
            st.push(i);
        }
        while(st.size()>1) {
            int num1 = st.pop();
            int num2 = st.pop();
            if(arr[num1][num2]==1) st.push(num2);  //num1 can't be celebrity as it knows num2
            else if(arr[num2][num1]==1) st.push(num1);  //num1 can be celebrity as num2 knows it but num2 can't be celebrity as it knows num1
            //even if num2 not knows num1, num2 still can't be a celebrity because if num2 is celebrity then num1 must know num2 as per first condition, so if both condition fails that means neither of them is a celebrity
        }
        if(st.isEmpty()) return -1;
        int x = st.pop();
        for(int i = 0; i<arr.length; i++) {  
            if(arr[x][i]==1 && x!=i) return -1;  //if x knows i and x != i that means x is not a celebrity
            else if(arr[i][x]==0) return -1;
        }
        return x;
    }

    public static void main(String[] args) {
        int[][] arr = {{1, 1, 0},
                       {0, 1, 1},
                       {0, 1, 1}};
        int result = celebrityIndex(arr);
        int result2 = celebrityIndex2(arr);
        System.out.println(result);
        System.out.println(result2);
    }
}
