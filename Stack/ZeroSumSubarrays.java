import java.util.*;

public class ZeroSumSubarrays {
    static void printZeroSumSubarrays(int[] arr) {
        Map<Integer, List<Integer>> map = new HashMap<>();
        int prefix = 0;
        map.put(0, new ArrayList<>(List.of(-1)));

        for (int i = 0; i < arr.length; i++) {
            prefix += arr[i];
            if (map.containsKey(prefix)) {
                for (int start : map.get(prefix)) {
                    System.out.println("Subarray from index " + (start + 1) + " to " + i);
                }
            }
            map.computeIfAbsent(prefix, key -> new ArrayList<>()).add(i);
        }
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, -3, 3, -1, 2};
        printZeroSumSubarrays(arr);
    }
}
