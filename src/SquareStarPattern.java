package Pattern_Printing;
import java.util.Scanner;
public class SquareStarPattern {

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            // Input number of rows
            System.out.print("Enter number of rows: ");
            int N = sc.nextInt();

            // Iterate through N rows
            for (int i = 1; i <= N; i++) {
                // Iterate over columns
                for (int j = 1; j <= N; j++) {
                    // Print star for each column
                    System.out.print("*");
                }
                // Move to the next line
                System.out.println();
            }

        }
    }


