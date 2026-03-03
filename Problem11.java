import java.util.Scanner;

public class Problem11 {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            int[] numbers = new int[5];
            int evenCount = 0;
            
            //ask for 5 integers
            System.out.println("Enter 5 integers:");
            for (int i = 0; i < numbers.length; i++) {
                System.out.print("Number " + (i + 1) + ": ");
                numbers[i] = scanner.nextInt();
            }
            System.out.println();
            System.out.println("You entered:");
    
            //print nums and count evens
            for (int i = 0; i < numbers.length; i++) {
                System.out.println(numbers[i]);
                
                if (numbers[i] % 2 == 0) {
                    evenCount++;
                }
            }
            System.out.println();
            System.out.println("Total even numbers: " + evenCount);
        }
    }
}