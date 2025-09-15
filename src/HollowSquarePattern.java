package Pattern_Printing;
import java.util.Scanner;
public class HollowSquarePattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input number of rows
        System.out.print("Enter number of rows: ");
        int N = sc.nextInt();

        // Iterate over each row
        for (int i = 1; i <= N; i++) {
            // Iterate over each column
            for (int j = 1; j <= N; j++) {
                if (i == 1 || i == N || j == 1 || j == N) {
                    // Print star for 1st, Nth row and column
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            // Move to the next line
            System.out.println();
        }

    }
}
