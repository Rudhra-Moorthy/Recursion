package com.recursion;

import java.util.Scanner;

public class Power {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        double x = sc.nextDouble();
        int n = sc.nextInt();
        System.out.println(x + " to the power of "+ n + ": " + myPow(x, n));
        sc.close();

    }

    private static double myPow(double x, int n) {

        long N = n;
        if(N < 0) {
            x = 1 / x;
            N = -N;
        }

        return fastPow(x, N);

    }

    private static double fastPow(double x, long n) {

        if(n == 0) {
            return 1.0;
        }

        double half = fastPow(x, n / 2);
        if(n % 2 == 0) {
            return half * half;
        }
        else {
            return half * half * x;
        }

    }
}
