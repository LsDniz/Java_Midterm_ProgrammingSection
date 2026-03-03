import java.util.Scanner;

public class Problem13 {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            int[] numbers = new int[5];

            //ask for 5 integers
            System.out.println("Enter 5 integers:");
            for (int i = 0; i < 5; i++) {
                System.out.print("Number " + (i + 1) + ": ");
                numbers[i] = input.nextInt();
            }

            //assume the first is the largest and sort through the array to find the largest
            int largest = numbers[0];
            //loop to find the actual largest num
            for (int i = 1; i < 5; i++) {
                if (numbers[i] > largest) {
                    largest = numbers[i];
                }
            }
            System.out.println();
            System.out.println("The largest number is: " + largest);
        }
    }
}