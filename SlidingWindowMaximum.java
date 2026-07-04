import java.util.Stack;

public class SlidingWindowMaximum {
    
    static void printArray(int[] arr) {
        for(int i : arr) {
            System.out.print(i + " ");
        }
        System.out.println();
    }

    static int[] slidingWindowMax(int[] arr, int k) {
        int[] brr = new int[arr.length-k+1];
        for(int i = 0; i<brr.length; i++) {
            int max = arr[i];
            for(int j = i; j<i+k; j++) {
                if(arr[j]>max) max = arr[j];
            }
            brr[i] = max;
        }
        return brr;
    }

    static int[] slidingWindowMax2(int[] arr, int k) {
        int[] brr = new int[arr.length-k+1];
        int[] nGI = nextGreaterIndex(arr);
        for(int i = 0; i<brr.length; i++) {
            int j = i;
            // int max = arr[i];
            while(nGI[j]<i+k)  j = nGI[j];
            brr[i] = arr[j];
            // while(j>=i && j<i+k) {   --> another way
            //     max = arr[j];
            //     j = nGI[j];
            // }
            // brr[i] = max;
        }
        return brr;
    }

    static int[] slidingWindowMax3(int[] arr, int k) {
        int[] brr = new int[arr.length-k+1];
        int[] nGI = nextGreaterIndex(arr);
        int j = 0;
        while(nGI[j]<k)  j = nGI[j];
            brr[0] = arr[j];
        for(int i = 1; i<brr.length; i++) {
            if(arr[i+k-1]>=arr[j]) {
                brr[i] = arr[i+k-1];
                j = i+k-1;
            }
            else {
                j = i;
                while(nGI[j]<i+k)  j = nGI[j];
                brr[i] = arr[j];
            }
        }
        return brr;
    }

    //Best Method
    static int[] slidingWindowMax4(int[] arr, int k) {  // T.C --> O(n) only one time loop is traversed
        int[] brr = new int[arr.length-k+1];
        int[] nGI = nextGreaterIndex(arr);
        int j = 0;
        for(int i = 0; i<brr.length; i++) {
            if(j<i) j = i;
            while(nGI[j]<i+k)  j = nGI[j];
            brr[i] = arr[j];
        }
        return brr;
    }

    static int[] slidingWindowMax5(int[] arr, int k) {
        int[] brr = new int[arr.length-k+1];
        int[] nGI = nextGreaterIndex(arr);
        int j = 0;
        int max = arr[j];
        for(int i = 0; i<brr.length; i++) {
            if(j>=i+k) j = i;
            while(j<i+k) {
                max = arr[j];
                j = nGI[j];
            }
            brr[i] = max;
        }
        return brr;
    }

    static int[] slidingWindowMax6(int[] arr, int k) {
        int[] brr = new int[arr.length-k+1];
        int j = 0;
        int max = 0;
        for(int i = 0; i<brr.length; i++) {
            if(max<i) max = j = i;
            while(j<i+k) {
                if(arr[max]<arr[j]) max = j;
                j++;
            }
            j = max;
            brr[i] = arr[max];
        }
        return brr;
    }

    static int[] nextGreaterIndex(int[] arr) {
        int[] nGI = new int[arr.length];
        Stack<Integer> st = new Stack<>();
        for(int i = 0; i<arr.length; i++) {
            nGI[i] = arr.length;
            while(st.size()>0 && arr[i]>arr[st.peek()]) {
                nGI[st.pop()] = i;
            }
            st.push(i);
        }
        return nGI;
    }
    public static void main(String[] args) {
        int[] arr = {1, 3, -1, -3, 5, 3, 6, 7};
        int k = 3;
        int[] result = slidingWindowMax6(arr, k);
        System.out.print("Given array : ");
        printArray(arr);
        System.out.print("Sliding Window Maximum arary : ");
        printArray(result);
    }
}
