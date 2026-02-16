package easy;

import java.util.Scanner;

public class ProductOfTwoNumbers {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int x = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Second Number: ");
        int y = sc.nextInt();
        sc.nextLine();

        System.out.println("The Product of " + x + " and " + y + ": " + product(x, y));
    }

    private static int product(int x, int y) {

        if(x < y) {
            return product(y, x);
        }

        else if(y != 0) {
            return x + product(x, y - 1);
        }
        else {
            return 0;
        }
    }

}
