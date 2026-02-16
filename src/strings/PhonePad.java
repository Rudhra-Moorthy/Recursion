package strings;

import java.util.ArrayList;
import java.util.List;

public class PhonePad {

    static String[] map = {"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};
    public static void main(String[] args) {
        System.out.println("No.of Combinations: " + padList("", "12"));
        System.out.println(letterCombinations("1235"));
    }

    public static List<String> letterCombinations(String digits) {
        if(digits == null || digits.isEmpty()) {
            return new ArrayList<>();
        }

        String s = digits.replaceAll("[0-1]", "");

        List<String> result = new ArrayList<>();
        padLetters("", s, result);
        return result;

    }

    private static void padLetters(String p, String up, List<String> result) {

        if(up.isEmpty()) {
            result.add(p);
            return;
        }

        int digit = up.charAt(0) - '0';
        String letters = map[digit];

        for(int i = 0; i < letters.length(); i++) {
            char ch = letters.charAt(i);
            padLetters(p + ch, up.substring(1), result);
        }
    }

    static int pad(String p, String up) {
        if(up.isEmpty()) {
            System.out.println(p);
            return 1;
        }
        int count = 0;
        int digit = up.charAt(0) - '0'; //  converts the digit character ('2') to digit(2)

        for(int i = (digit - 1) * 3; i < digit * 3; i++) {
            char ch = (char)('a' + i);
            count += pad(p + ch, up.substring(1));
        }

        return count;
    }

    static List<String> padList(String p, String up) {
        if(up.isEmpty()) {
            List<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        int digit = up.charAt(0) - '0'; //  converts the digit character ('2') to digit(2)
        List<String> list = new ArrayList<>();
        for(int i = (digit - 1) * 3; i < digit * 3; i++) {
            char ch = (char)('a' + i);
            list.addAll(padList(p + ch, up.substring(1)));
        }

        return list;
    }

}
