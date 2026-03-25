package patterns;

import java.util.Scanner;

public class InvertedTriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        invertedTriangle(n);
        sc.close();
    }

    static void invertedTriangle(int n) {

        for(int i = 0; i < n; i++) {
            // spaces
            for(int s = 0; s < i; s++) {
                System.out.print(" ");
            }

            // stars
            for(int star = 1; star <= n - i; star++) {
                System.out.print("* ");
            }

            System.out.println();
        }

    }
}
