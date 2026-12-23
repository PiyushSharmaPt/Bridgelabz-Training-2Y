import java.util.Scanner;

public class StoreValues {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] values = new double[10];
        double total = 0.0;
        int index = 0;

        System.out.println("Enter numbers (0 or negative to stop, max 10):");

        // Keep taking input until 0, negative or array is full
        while (true) {
            double num = sc.nextDouble();

            if (num <= 0 || index == 10) {
                break;
            }

            values[index] = num;
            index++;
        }

        // Print stored numbers and calculate sum
        System.out.println("Entered numbers:");
        for (int i = 0; i < index; i++) {
            System.out.print(values[i] + " ");
            total += values[i];
        }

        System.out.println("
Total sum = " + total);
        sc.close();
    }
}
