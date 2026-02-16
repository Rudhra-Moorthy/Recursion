package easy;

import java.util.Scanner;

public class CountZeros {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println("The count of zero in " + n +": " + countZeros(n));
    }

    private static int countZeros(int n) {
        return helper(n, 0);
    }

    static int helper(int n, int count) {
        if(n == 0) {
            return count;
        }
        if(n % 10 == 0) {
            return helper(n / 10, ++count);
        }
        return helper(n / 10, count);
    }
}
