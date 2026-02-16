package easy;

import java.util.Scanner;

public class DigitSum {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        sc.nextLine();

        System.out.println("Sum of " + n + " numbers: " +sum(n));
        sc.close();
    }

    static int sum(int n) {
        if(n == 0) {
            return 0;
        }
        return (n % 10) +  sum(n / 10);
    }

}
