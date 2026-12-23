import java.util.*;

public class SortStackRecursively {
    static void sortedInsert(Stack<Integer> st, int x) {
        if (st.isEmpty() || st.peek() <= x) {
            st.push(x);
            return;
        }
        int top = st.pop();
        sortedInsert(st, x);
        st.push(top);
    }

    static void sort(Stack<Integer> st) {
        if (st.isEmpty()) return;
        int x = st.pop();
        sort(st);
        sortedInsert(st, x);
    }

    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(3); st.push(1); st.push(4); st.push(2);
        sort(st);
        System.out.println(st);
    }
}
