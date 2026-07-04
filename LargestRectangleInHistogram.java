import java.util.Stack;

public class LargestRectangleInHistogram {
    
    static int largestRectangleArea(int[] heights) {
        int maxArea = heights[0];
        int dummyArea = maxArea;
        for(int i = 0; i<heights.length; i++) {
            int smallestHeight = heights[i];
            for(int j = i; j<heights.length; j++) {
                if(heights[j]<=smallestHeight) smallestHeight = heights[j];
                dummyArea = smallestHeight * (j-i+1);
                if(dummyArea >= maxArea) maxArea = dummyArea;
            }
        }
        return maxArea;
    }

    static int[] nextSmallerElement(int[] arr) {
        Stack<Integer> st = new Stack<>();
        int[] brr = new int[arr.length];
        for(int i = 0; i<arr.length; i++) {
            brr[i] = arr.length;  //considering if an element has no next smaller element then it is present at the index arr.length
            while(st.size()>0 && arr[i]<arr[st.peek()]) {
                brr[st.pop()] = i;
            }
            st.push(i);
        }
        return brr;
    }

    static int[] prevSmallerElement(int[] arr) {
        Stack<Integer> st = new Stack<>();
        int[] brr = new int[arr.length];
        for(int i = 0; i<arr.length; i++) {
            while(st.size()>0 && arr[st.peek()]>arr[i]) {
                st.pop();
            }
            if(st.isEmpty()) brr[i] = -1;  //if an element has no previous smaller element then it is present at -1
            else brr[i] = st.peek();
            st.push(i);
        }
        return brr;
    }

    static int largestRectangleArea2(int[] heights) {
        int maxArea = heights[0];
        int[] nSE = nextSmallerElement(heights);
        int[] pSE = prevSmallerElement(heights);
        for(int i = 0; i<heights.length; i++) {
            int length = nSE[i]-pSE[i]-1; //(nSE[i]-i) + (i-pSE[i]) - 1
            int dummyArea = length * heights[i];
            if(dummyArea > maxArea) maxArea = dummyArea;
        }
        return maxArea;
    }
    public static void main(String[] args) {
        int[] heights = {2, 1, 5, 6, 2, 3};
        int result = largestRectangleArea(heights);
        System.out.println("Largest Rectangle Area is : " + result);
    }
}
