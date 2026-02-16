package com.recursion;

import java.util.Scanner;

public class SpecialFibonacci {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter f(0): ");
        int a = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter f(1): ");
        int b = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter number for nth fibonacci number: ");
        int n = sc.nextInt();
        sc.nextLine();
        System.out.println("\nFibonacci number of " + n + ": " + specialFibonacci(a, b, n));
        sc.close();
    }

    private static int specialFibonacci(int a, int b, int n) {

        if(n == 0) {

            return a;
        }
        if(n == 1) {
            return b;
        }
        if(n == 2) {
            return a ^ b;
        }
        return specialFibonacci(a, b, n % 3);

    }

}
