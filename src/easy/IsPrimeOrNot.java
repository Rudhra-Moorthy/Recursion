package easy;

import java.util.Scanner;

public class IsPrimeOrNot {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int n = sc.nextInt();
        sc.nextLine();
        if(isPrime(n)) {
            System.out.println(n + " is a Prime Number.");
        }
        else {
            System.out.println(n + " is not Prime Number.");
        }
    }

    private static boolean isPrime(int n) {
        return primeHelper(n, 2);
    }

    private static boolean primeHelper(int n, int i) {
        if(n <= 2) {
            return n == 2;
        }
        if(n % i == 0) {
            return false;
        }
        if(i * i > n) {
            return true;
        }
        return primeHelper(n, i + 1);

    }

}
