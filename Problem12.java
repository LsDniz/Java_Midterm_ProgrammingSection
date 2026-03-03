import java.util.Scanner;

public class Problem12 {
    public static void main(String[] args) {

        //ask for number
        try ( Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter a number: ");
            int number = scanner.nextInt();
            
            System.out.println();
            System.out.println("Multiplication Table for " + number + ":");
            System.out.println();
            
            //loop from 1 to 10 and print multiplication table
            for (int i = 1; i <= 10; i++) {
                
                System.out.println(number + " x " + i + " = " + (number * i));
            }
        }
    }
}