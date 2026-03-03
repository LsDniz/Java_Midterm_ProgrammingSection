import java.util.Scanner;

public class Problem17 {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            //variables to store the sum and the number entered by the user
            int sum = 0;
            int number = 0;

            //ask for numbers until the user enters -1 to stop
            System.out.println("Enter numbers (-1 to stop):");
            while (number != -1) {
                System.out.print("Enter a number: ");
                number = input.nextInt();
                if (number != -1) {
                    sum = sum + number;
                }
            }

            //once -1 is entered, loop stops and the total sum printed
            System.out.println();
            System.out.println("Total sum: " + sum);
        }
    }
}