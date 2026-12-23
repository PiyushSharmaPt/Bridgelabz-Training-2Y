import java.util.*;

public class LongestConsecutiveSequence {
    static int longestConsecutive(int[] arr) {
        Set<Integer> set = new HashSet<>();
        for (int x : arr) set.add(x);

        int best = 0;
        for (int x : set) {
            if (!set.contains(x - 1)) {
                int current = x, length = 1;
                while (set.contains(current + 1)) {
                    current++;
                    length++;
                }
                best = Math.max(best, length);
            }
        }
        return best;
    }

    public static void main(String[] args) {
        int[] arr = {100, 4, 200, 1, 3, 2};
        System.out.println(longestConsecutive(arr));
    }
}
