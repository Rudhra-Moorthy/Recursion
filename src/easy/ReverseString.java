package easy;

import java.util.Arrays;

public class ReverseString {

    public static void main(String[] args) {
        char[] s = {'h', 'e', 'l', 'l', 'o'};
        System.out.println("Before Reversing: " + Arrays.toString(s));
        reverse(s);
        System.out.println("After Reversing: " + Arrays.toString(s));
    }

    private static void reverse(char[] s) {
        helper(s, 0, s.length - 1);
    }

    private static void helper(char[] s, int left, int right) {
        if(left >= right) {
            return;
        }
        swap(s, left, right);
        helper(s, ++left, --right);
    }

    private static void swap(char[] s, int left, int right) {
        char temp = s[left];
        s[left] = s[right];
        s[right] = temp;
    }

}
