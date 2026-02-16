package easy;

public class RemoveAllConsecutiveDuplicates {


    public static void main(String[] args) {
        String str = "aaaaabbbcccddd";
        System.out.println("Result: " + removeDuplicates(str));

    }

    private static String removeDuplicates(String str) {
        StringBuilder result = new StringBuilder();
        removeDuplicatesHelper('\0', 0, str, result);
        return result.toString();
    }

    private static void removeDuplicatesHelper(char prev, int index, String str, StringBuilder result) {
        if(index == str.length()) {
            return;
        }

        if(str.charAt(index) != prev) {
            result.append(str.charAt(index));
        }
        removeDuplicatesHelper(str.charAt(index), index + 1, str, result);
    }
}
