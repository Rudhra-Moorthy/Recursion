package easy;

import java.util.Scanner;

public class DigitProduct {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        sc.nextLine();

        System.out.println("Sum of " + n + " numbers: " +product(n));
        sc.close();
    }

    static int product(int n) {
        if(n % 10 == n ) {
            return n;
        }
        return (n % 10) *  product(n / 10);
    }

}
