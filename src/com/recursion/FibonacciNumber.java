package com.recursion;

import java.util.Scanner;

public class FibonacciNumber {

    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(n + "th fibonacci number: " + nthFibonacciNumber(n));
        sc.close();
    }

    static int nthFibonacciNumber(int n) {
        return (int)((Math.pow(((1 + Math.sqrt(5)) / 2),n) - Math.pow(((1 - Math.sqrt(5)) / 2),n)) / Math.sqrt(5));
    }

    private static int fibonacci(int n) {
        if(n <= 1) {
            return n;
        }
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

}
