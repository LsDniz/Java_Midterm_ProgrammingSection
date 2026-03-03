import java.util.Scanner;

public class Problem20 {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            //array to store 5 names
            String[] names = new String[5];
            //ask for 5 names
            System.out.println("Enter 5 names:");

            for (int i = 0; i < 5; i++) {
                System.out.print("Name " + (i + 1) + ": ");
                names[i] = input.nextLine();
            }

            //name to search for
            System.out.print("\nEnter a name to search: ");
            String searchName = input.nextLine();

            //-1 for not found
            int indexFound = -1;

            //loop to search through array
            for (int i = 0; i < 5; i++) {

                //use equals to compare strings and break if similar name is found 
                if (names[i].equals(searchName)) {
                    indexFound = i;
                    break;
                }
            }

            //display results of search
            //either found at certain index or not found
            if (indexFound != -1) {
                System.out.println("Name found at index: " + indexFound);
            } else {
                System.out.println("Name not found");
            }
        }
    }
}