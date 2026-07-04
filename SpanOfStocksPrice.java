import java.util.Stack;

public class SpanOfStocksPrice {
    /* Span of stock's price for a day is given by the maximum number of 
    consecutive days (starting from that day and going backward) for which stock's price
     is less than or equal to the price of that day. */
    
    static void printArray(int[] price) {
        if(price.length == 0) {
            System.out.println("Empty Array");
            return;
        }
        for(int i : price) {
            System.out.print(i + " ");
        }
        System.out.println();
    } 

    static int[] span(int[] price) {
        int[] brr = new int[price.length];
        for(int i = price.length-1; i>=0; i--) {
            int sum = 0;
            for(int j = i; j>=0; j--) {
                if(price[j]<=price[i]) sum++;
                else break;
            }
            brr[i] = sum;
        }
        return brr;
    } 

    static int[] span2(int[] price) {
        int[] brr = new int[price.length];
        for(int i = 0; i<price.length; i++) {
            brr[i] = 1;
            for(int j = i-1; j>=0; j--) {
                if(price[j] > price[i]) break;
                else brr[i]++;
            }
         }
        return brr;
    }

    static int[] span3(int[] price) {
        Stack<Integer> st = new Stack<>();
        int[] brr = new int[price.length];
        for(int i = 0; i<price.length; i++) {
            while(st.size()>0 && (st.peek()/10)<=(price[i]))   st.pop();

            if(st.isEmpty()) brr[i] = i+1;
            else brr[i] = i - (st.peek()%10);

            int num = price[i]*10 + i;  //merged index at the end
            st.push(num);
        }
        return brr;
    }

    static int[] span4(int[] price) {  //finding previous greater element and then calculating the distance using indices....previous greater element is just like next greater element but in backward direction
        Stack<Integer> st = new Stack<>();
        int[] brr = new int[price.length];
        for(int i = 0; i<price.length; i++) {
            while(st.size()>0 && price[st.peek()]<=price[i]) st.pop();
            if(st.isEmpty()) brr[i] = i+1;
            else brr[i] = i-st.peek();
            st.push(i);
        }
        return brr;
    }

    static int[] span5(int[] price) {
        Stack<Integer> st = new Stack<>();
        int[] brr = new int[price.length];
        for(int i = price.length-1; i>=0; i--) {
            brr[i] = i+1;
            while(st.size()>0 && price[st.peek()]<price[i]) {
                brr[st.peek()] = st.pop() - i;  
            }
            st.push(i);
        }
        // while(!st.isEmpty()) brr[st.peek()] = st.pop()+1;  --> brr[i] = i+1; handles these conditions 
        return brr;
    }
    public static void main(String[] args) {
        int[] price = {100, 80, 60, 70, 60, 75, 85, 105};
        System.out.print("Stock's Price : ");
        printArray(price);
        int[] arr = span(price);
        System.out.print("Span of each day : ");
        printArray(arr);
        int[] brr = span2(price);
        System.out.print("Span of each day : ");
        printArray(brr);
        int[] crr = span3(price);
        System.out.print("Span of each day : ");
        printArray(crr);
        int[] drr = span4(price);
        System.out.print("Span of each day : ");
        printArray(drr);
        int[] err = span5(price);
        System.out.print("Span of each day : ");
        printArray(err);
    }
}