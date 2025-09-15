package Pattern_Printing;
import java.util.Scanner;
public class ReversePyramidPattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int rows = sc.nextInt();

        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j < i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= (rows * 2 - (2 * i - 1)); j++) {
                System.out.print("*");
            }
            System.out.println();
        }

    }
}
