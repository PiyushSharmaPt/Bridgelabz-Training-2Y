import java.util.*;

public class StockSpan {
    static int[] calculateSpan(int[] price) {
        int[] span = new int[price.length];
        Stack<Integer> st = new Stack<>();
        for (int i = 0; i < price.length; i++) {
            while (!st.isEmpty() && price[st.peek()] <= price[i]) st.pop();
            span[i] = st.isEmpty() ? i + 1 : i - st.peek();
            st.push(i);
        }
        return span;
    }

    public static void main(String[] args) {
        int[] price = {100, 80, 60, 70, 60, 75, 85};
        System.out.println(Arrays.toString(calculateSpan(price)));
    }
}
