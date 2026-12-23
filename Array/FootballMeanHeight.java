import java.util.Scanner;

public class FootballMeanHeight {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] heights = new double[11];
        double sum = 0.0;

        // Taking height input for 11 players
        System.out.println("Enter heights of 11 football players:");
        for (int i = 0; i < heights.length; i++) {
            heights[i] = sc.nextDouble();
            if (heights[i] <= 0) {
                System.out.println("Invalid height. Enter again.");
                i--;
            }
        }

        // Calculating total sum
        for (int i = 0; i < heights.length; i++) {
            sum += heights[i];
        }

        double mean = sum / heights.length;
        System.out.println("Mean height of the team: " + mean);

        sc.close();
    }
}
