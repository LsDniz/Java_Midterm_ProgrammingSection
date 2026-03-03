import java.util.Scanner;

public class Problem18 {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {

            //ask for number of rows
            System.out.print("Enter number of rows: ");
            int rows = input.nextInt();

            //ask for number of columns
            System.out.print("Enter number of columns: ");
            int cols = input.nextInt();

            //make 2D array for the matrix
            int[][] matrix = new int[rows][cols];
            System.out.println();
            System.out.println("Enter the values for the matrix:");

            //fill matrix with user input
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    System.out.print("Enter value for row " + i + ", column " + j + ": ");
                    matrix[i][j] = input.nextInt();
                }
            }

            System.out.println();
            System.out.println("The matrix is:");

            //make the matrix print nicely 
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {

                    System.out.print(matrix[i][j] + " ");
                }
                //move through each line
                System.out.println();
            }
        }
    }
}