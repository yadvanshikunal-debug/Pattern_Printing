package Pattern_Printing;
import java.util.Scanner;
public class XPattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int count = N * 2 - 1;

        for (int i = 1; i <= count; i++) {
            for (int j = 1; j <= count; j++) {
                if (j == i || j == (count - i + 1))
                    System.out.print("*");
                else
                    System.out.print(" ");
            }
            System.out.println();
        }

    }
}
