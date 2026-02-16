package easy;

import java.util.Scanner;

public class StringLength {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();

        System.out.println("Length of " + str + ": " + length(str));
    }

    private static int length(String str) {
        if(str.isEmpty()) {
            return 0;
        }
        return length(str.substring(1)) + 1;
    }

}
