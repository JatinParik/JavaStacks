import java.util.*;

public class RemoveConsecutiveSubsequnces {

    static void printArray(int[] arr) {
        if(arr.length == 0) {
            System.out.println("Empty Array");
            return;
        }
        for(int i : arr) {
            System.out.print(i + " ");
        }
        System.out.println();
    }

    static int[] inputArray() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements : ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.print("Enter elements : ");
        for(int i = 0; i<n; i++) {
            arr[i] = sc.nextInt();
        }
        return arr;
    }
    
    static int[] removeSubsequences(int[] arr) {
        Stack<Integer> st = new Stack<>();
        boolean flag = false; 
        int i = 0; 
        while(i < arr.length) {
            while(i<arr.length-1 &&  arr[i] == arr[i+1]) {
                i++;
                flag = true;
            }
            if(flag) i++;
            else st.push(arr[i++]);
            flag = false;
        }
        int[] brr = new int[st.size()];
        for(int j = brr.length-1; j>=0; j--) {
            brr[j] = st.pop();
        }
        return brr;
    }

    static int[] removeSubsequences2(int[] arr) {
        Stack<Integer> st = new Stack<>();
        for(int i = 0; i<arr.length; i++) {
            st.push(arr[i]);
        }
        Stack<Integer> gt = new Stack<>();
        while(!st.isEmpty()) {
            boolean flag = false;
            int x = st.pop();
            while(st.size() > 0 && st.peek() == x) {
                st.pop();
                flag = true;
            }
            if(!flag) gt.push(x);
        }
        int[] brr = new int[gt.size()];
        for(int i = 0; i<brr.length; i++) {
            brr[i] = gt.pop();
        }
        return brr;
    }

    static int[] removeSubsequences3(int[] arr) {
        Stack<Integer> st = new Stack<>();
        for(int i = 0; i<arr.length; i++) {
           if(st.isEmpty() || arr[i] != st.peek()) st.push(arr[i]);
           else if(i == arr.length-1 || arr[i] != arr[i+1]) st.pop();
        }
        int[] brr = new int[st.size()];  
        for(int i = brr.length-1; i>=0; i--) {
            brr[i] = st.pop();
        }  
        return brr; 
    }
    public static void main(String[] args) {
        int[] a = inputArray();
        int[] arr = removeSubsequences(a);
        int[] brr = removeSubsequences2(a);
        int[] crr = removeSubsequences3(a);
        printArray(arr);
        printArray(brr);
        printArray(crr);
    }
}
