
import java.util.Stack;

// Design an algorithm that collects daily price quotes for some stock and returns the span of that stock's price for the current day.

// The span of the stock's price in one day is the maximum number of consecutive days (starting from that day and going backward) for which the stock price was less than or equal to the price of that day.

// For example, if the prices of the stock in the last four days are [7,2,1,2] and the price of the stock today is 2, then the span of today is 4 because starting from today, the price of the stock was less than or equal to 2 for 4 consecutive days.
// Also, if the prices of the stock in the last four days is [7,34,1,2] and the price of the stock today is 8, then the span of today is 3 because starting from today, the price of the stock was less than or equal 8 for 3 consecutive days.

// Example 1:

// Input
// ["StockSpanner", "next", "next", "next", "next", "next", "next", "next"]
// [[], [100], [80], [60], [70], [60], [75], [85]]
// Output
// [null, 1, 1, 1, 2, 1, 4, 6]


public class OnlineStockSpan {
    Stack<int[]> st = new Stack<>();
    
    public int next(int price) {
        
        int span = 1;

        while(!st.isEmpty() && st.peek()[0] <= price){
            span += st.peek()[1];
            st.pop();
        }

        st.push(new int[]{price,span});

        return span;
    }
    public static void main(String[] args) {
        
        OnlineStockSpan stockSpanner = new OnlineStockSpan();
        
        int[] prices = {100, 80, 60, 70, 60, 75, 85};
        for(int price : prices){
            System.out.print(stockSpanner.next(price) + " ");
        }
    }
}
