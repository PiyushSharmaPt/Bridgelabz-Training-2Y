import java.util.*;

public class PairWithGivenSum {
    static boolean hasPair(int[] arr, int target) {
        Set<Integer> seen = new HashSet<>();
        for (int x : arr) {
            if (seen.contains(target - x)) return true;
            seen.add(x);
        }
        return false;
    }

    public static void main(String[] args) {
        int[] arr = {2, 7, 11, 15};
        System.out.println(hasPair(arr, 9));
    }
}
