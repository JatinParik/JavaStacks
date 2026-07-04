import java.util.Stack;

public class NextGreaterRightElement {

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
    
    static int[] nextGreater(int[] arr) {   // T.C --> O(n2)
        int[] brr = new int[arr.length];
        for(int i = 0; i<arr.length; i++) {
            brr[i] = -1;
            for(int j = i+1; j<arr.length; j++) {
                if(arr[i] < arr[j]) {
                    brr[i] = arr[j];
                    break;
                }
            }
        }
        return brr;
    }

    static int[] nextGreater2(int[] arr) {  //T.C --> O(n)
        int[] brr = new int[arr.length];
        Stack<Integer> st = new Stack<>();
        for(int i = arr.length-1; i>=0; i--) {
            while(!st.isEmpty()) {
                if(st.peek()>arr[i]) {
                    brr[i] = st.peek();
                    break;
                } else st.pop();
            }
            if(st.isEmpty()) brr[i] = -1;
            st.push(arr[i]);
        }
        return brr;
    }

    static int[] nextGreater3(int[] arr) {   //T.C --> O(n)
        Stack<Integer> st = new Stack<>();
        int[] brr = new int[arr.length];
        for(int i = arr.length-1; i>=0; i--) {
            while(st.size() > 0 && arr[i]>st.peek()) st.pop();
            if(st.isEmpty()) brr[i] = -1;
            else brr[i] = st.peek();
            st.push(arr[i]);
        }
        return brr;
    }

    static int[] nextGreater4(int[] arr) {   //T.C --> O(n)
        Stack<Integer> st = new Stack<>();
        int[] brr = new int[arr.length];
        for(int i = 0; i<arr.length; i++) {
            brr[i] = -1;
            while(st.size() > 0 && arr[st.peek()] < arr[i])   brr[st.pop()] = arr[i];
            st.push(i);
        }
        return brr;
    }

    public static void main(String[] args) {
        int[] arr = {1, 3, 8, 5, 3, 4};
        System.out.print("Given array : ");
        printArray(arr);
        int[] brr = nextGreater4(arr);
        System.out.print("Next Greater array : ");
        printArray(brr);
    }
}
