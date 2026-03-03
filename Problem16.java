import java.util.Scanner;

public class Problem16 {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            //array for the 6 numbers
            int[] numbers = new int[6];
            //ask for 6 numbers
            System.out.println("Enter 6 numbers:");
            for (int i = 0; i < 6; i++) {
                System.out.print("Number " + (i + 1) + ": ");
                numbers[i] = input.nextInt();
            }
            System.out.println();
            System.out.println("Numbers in reverse order:");

            //will loop through the array backwards and print the numbers in reverse order
            for (int i = 5; i >= 0; i--) {
                System.out.println(numbers[i]);
            }
        }
    }
}