import java.util.Scanner;

public class Problem14 {
    public static void main(String[] args) {

        try (Scanner input = new Scanner(System.in)) {
            int[] scores = new int[5];

            int sum = 0;

            //ask for 5 student scores
            //then add them up for total to calculate average later
            System.out.println("Enter 5 student scores:");
            for (int i = 0; i < 5; i++) {
                System.out.print("Score " + (i + 1) + ": ");
                scores[i] = input.nextInt();
                sum = sum + scores[i];
            }

            //caluculate average
            double average = sum / 5.0;
            System.out.println();
            System.out.println("Average score: " + average);

            //pass or fail based on average
            if (average >= 50) {
                System.out.println("Pass");
            } else {
                System.out.println("Fail");
            }
        }
    }
}