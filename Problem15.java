import java.util.Scanner;

public class Problem15 {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            //ask for positive integer 
            System.out.print("Enter a positive integer: ");
            int n = input.nextInt();
            System.out.println();

            //loop through the number and print slowly increasing numbers
            for (int i = 1; i <= n; i++) {
                for (int j = 1; j <= i; j++) {
                    System.out.print(j);
                }
                //move to the next line after each row is printed
                System.out.println();
            }
        }
    }
}