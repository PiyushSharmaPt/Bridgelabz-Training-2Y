import java.util.*;

public class SlidingWindowMaximum {
    static int[] maxSlidingWindow(int[] arr, int k) {
        if (k <= 0 || k > arr.length) return new int[0];
        Deque<Integer> dq = new ArrayDeque<>();
        int[] ans = new int[arr.length - k + 1];
        int idx = 0;

        for (int i = 0; i < arr.length; i++) {
            while (!dq.isEmpty() && dq.peekFirst() <= i - k) dq.pollFirst();
            while (!dq.isEmpty() && arr[dq.peekLast()] <= arr[i]) dq.pollLast();
            dq.offerLast(i);
            if (i >= k - 1) ans[idx++] = arr[dq.peekFirst()];
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] arr = {1, 3, -1, -3, 5, 3, 6, 7};
        System.out.println(Arrays.toString(maxSlidingWindow(arr, 3)));
    }
}
