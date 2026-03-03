import java.util.Scanner;

public class Problem19 {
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

            //enter number to search
            System.out.print("\nEnter a number to search: ");
            int target = input.nextInt();
            boolean found = false;

            //search array
            for (int i = 0; i < 6; i++) {
                if (numbers[i] == target) {
                    found = true;
                    //once found break from loop
                    break;
                }
            }

            //print if found or if not found
            if (found) {
                System.out.println("Found");
            } else {
                System.out.println("Not Found");
            }
        }
    }
}