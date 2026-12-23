public class CircularTour {
    static int findStart(int[] petrol, int[] distance) {
        int total = 0, tank = 0, start = 0;
        for (int i = 0; i < petrol.length; i++) {
            int gain = petrol[i] - distance[i];
            total += gain;
            tank += gain;
            if (tank < 0) {
                start = i + 1;
                tank = 0;
            }
        }
        return total < 0 ? -1 : start;
    }

    public static void main(String[] args) {
        int[] petrol = {4, 6, 7, 4};
        int[] distance = {6, 5, 3, 5};
        System.out.println(findStart(petrol, distance));
    }
}
