package patterns;

import java.util.Scanner;

public class FibonacciPattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        fibonacciNumberPattern(n);
        sc.close();
    }

    static void fibonacciNumberPattern(int n) {
        long a = 0, b = 1;
        int count = 1;

        for(int i = 1; i <= n; i++) {
            for(int j = 0; j < count; j++) {
                System.out.print(a + " ");
                long c = a + b;
                a = b;
                b = c;
            }
            System.out.println();
            count++;
        }
    }
}
